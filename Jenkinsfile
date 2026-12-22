// Pipeline de Quality Engineering y Continuous Testing para Spring PetClinic.
// Agente: Windows (bat/powershell). Las credenciales se leen de Jenkins: nunca se escriben aqui.
//
// Flujo: Checkout -> Build + tests + JaCoCo (>= 90 %) -> SonarQube -> Quality Gate (bloqueante)
//        -> Mutation testing -> Backend + health check -> Newman -> Frontend + health check
//        -> Playwright smoke -> Analisis de impacto con IA (headless) -> Informes
pipeline {
    agent any

    tools {
        jdk 'JDK 21'
    }

    triggers {
        // Lo activa el webhook de GitHub (evento push) a traves de /github-webhook/.
        githubPush()
    }

    parameters {
        booleanParam(name: 'RUN_AI_ANALYSIS', defaultValue: false,
            description: 'Envia el diff y un resumen de resultados al agente IA externo elegido. Activar solo si se acepta compartir ese codigo con el proveedor.')
        choice(name: 'AI_AGENT', choices: ['gemini', 'claude'],
            description: 'CLI del agente IA en modo headless.')
        string(name: 'AI_BASE_REF', defaultValue: '', trim: true,
            description: 'Commit base del analisis IA. Vacio: cambios desde el ultimo build correcto. 3517691 = proyecto original, antes de la practica.')
    }

    options {
        disableConcurrentBuilds()
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    environment {
        BACKEND_URL       = 'http://127.0.0.1:9966/petclinic'
        FRONTEND_URL      = 'http://127.0.0.1:4200'
        FRONTEND_REPO     = 'https://github.com/JoanValdezIMP/spring-petclinic-angular.git'
        // Angular 16 necesita Node 18; el resto de herramientas usan el Node del sistema.
        NODE18_HOME       = 'C:\\Users\\valde\\curseforge\\Downloads\\node-v18.20.8-win-x64\\node-v18.20.8-win-x64'
        PLAYWRIGHT_BROWSERS_PATH = 'C:\\Users\\valde\\AppData\\Local\\ms-playwright'
        AI_CLI_DIR        = 'C:\\Users\\valde\\AppData\\Roaming\\npm'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                bat 'git log -1 --oneline'
            }
        }

        stage('Build, unit tests y JaCoCo') {
            steps {
                // verify ejecuta los tests, genera JaCoCo y aplica jacoco:check (lineas >= 90 %, ramas >= 80 %).
                bat 'call mvnw.cmd -B clean verify'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
                }
            }
        }

        stage('SonarQube analysis') {
            steps {
                withSonarQubeEnv('SonarQube-local') {
                    bat '''
                        @echo off
                        set "SONAR_TOKEN=%SONAR_AUTH_TOKEN%"
                        call mvnw.cmd -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar "-Dsonar.projectKey=petclinic-backend" "-Dsonar.host.url=%SONAR_HOST_URL%"
                    '''
                }
            }
        }

        stage('Quality Gate') {
            steps {
                // Bloqueante: si el gate no es OK, el pipeline falla y no continua.
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true, webhookSecretId: 'sonarqube-webhook-secret'
                }
            }
        }

        stage('Mutation testing (PIT)') {
            steps {
                // Falla si el mutation score baja del 70 % (mutationThreshold en pom.xml).
                bat 'call mvnw.cmd -B org.pitest:pitest-maven:mutationCoverage'
            }
        }

        stage('Arrancar backend') {
            steps {
                powershell '''
                    $jar = Get-ChildItem target\\*.jar | Where-Object { $_.Name -notlike '*plain*' } | Select-Object -First 1
                    if (-not $jar) { throw 'No se encontro el JAR del backend.' }
                    $java = Join-Path $env:JAVA_HOME 'bin\\java.exe'
                    & .\\ci\\start-service.ps1 -Name backend `
                        -Command "`"$java`" -jar `"$($jar.FullName)`"" `
                        -HealthUrl "$env:BACKEND_URL/actuator/health" -TimeoutSeconds 180
                '''
            }
        }

        stage('Instalar herramientas de test') {
            steps {
                dir('tests') {
                    bat 'npm ci --no-audit --no-fund'
                    bat 'npx playwright install chromium'
                }
            }
        }

        stage('API tests (Newman)') {
            steps {
                dir('tests') {
                    bat 'npx newman run api/petclinic.postman_collection.json -e api/jenkins.postman_environment.json -r cli,htmlextra,junit --reporter-htmlextra-export reports/newman-report.html --reporter-junit-export reports/newman-junit.xml --timeout-request 10000'
                }
            }
        }

        stage('Arrancar frontend') {
            steps {
                dir('frontend') {
                    git url: env.FRONTEND_REPO, branch: 'master', changelog: false, poll: false
                    bat '''
                        set "PATH=%NODE18_HOME%;%PATH%"
                        node --version
                        call npm ci --no-audit --no-fund
                    '''
                    powershell '''
                        # El proceso WMI no hereda el PATH del paso: se antepone Node 18 en el comando.
                        $ng = Join-Path (Get-Location) 'node_modules\\.bin\\ng.cmd'
                        & ..\\ci\\start-service.ps1 -Name frontend `
                            -Command "set `"PATH=$env:NODE18_HOME;%PATH%`" && `"$ng`" serve --port 4200 --host 127.0.0.1" `
                            -HealthUrl "$env:FRONTEND_URL/" -TimeoutSeconds 300
                    '''
                }
            }
        }

        stage('Smoke E2E (Playwright)') {
            steps {
                dir('tests') {
                    bat 'npx playwright test --config e2e/playwright.config.ts'
                }
            }
        }

        stage('Impact analysis IA (headless)') {
            when { expression { params.RUN_AI_ANALYSIS } }
            steps {
                withCredentials([string(credentialsId: 'ai-agent-api-key', variable: 'AI_API_KEY')]) {
                    powershell '.\\ci\\ai-impact-analysis.ps1 -Agent $env:AI_AGENT -BaseRef "$env:AI_BASE_REF"'
                }
            }
        }
    }

    post {
        always {
            powershell '''
                & .\\ci\\stop-service.ps1 -Name frontend
                & .\\ci\\stop-service.ps1 -Name backend
            '''
            junit testResults: 'tests/reports/*-junit.xml', allowEmptyResults: true
            archiveArtifacts allowEmptyArchive: true, artifacts: [
                'target/site/jacoco/**',
                'target/pit-reports/**',
                'tests/reports/**',
                'reports/ai/**',
                'ci-logs/*.log'
            ].join(',')
            publishHTML([reportName: 'JaCoCo', reportDir: 'target/site/jacoco', reportFiles: 'index.html',
                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
            publishHTML([reportName: 'PIT', reportDir: 'target/pit-reports', reportFiles: 'index.html',
                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
            publishHTML([reportName: 'Newman', reportDir: 'tests/reports', reportFiles: 'newman-report.html',
                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
            publishHTML([reportName: 'Playwright', reportDir: 'tests/reports/playwright-html', reportFiles: 'index.html',
                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
        }
    }
}

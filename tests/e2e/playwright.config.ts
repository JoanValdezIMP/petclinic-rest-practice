import { defineConfig } from '@playwright/test';

// Smoke E2E: un solo navegador, sin reintentos ocultos y con informes para Jenkins.
export default defineConfig({
  testDir: '.',
  timeout: 30_000,
  retries: 0,
  workers: 1,
  reporter: [
    ['list'],
    ['junit', { outputFile: '../reports/playwright-junit.xml' }],
    ['html', { outputFolder: '../reports/playwright-html', open: 'never' }],
  ],
  use: {
    baseURL: process.env.FRONTEND_URL ?? 'http://localhost:4200',
    headless: true,
    screenshot: 'only-on-failure',
    trace: 'retain-on-failure',
  },
  projects: [{ name: 'chromium', use: { browserName: 'chromium' } }],
});

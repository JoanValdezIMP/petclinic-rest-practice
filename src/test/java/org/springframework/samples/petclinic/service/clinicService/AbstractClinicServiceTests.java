/*
 * Copyright 2002-2017 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.service.clinicService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.samples.petclinic.util.EntityUtils;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * <p> Base class for {@link ClinicService} integration tests. </p> <p> Subclasses should specify Spring context
 * configuration using {@link ContextConfiguration @ContextConfiguration} annotation </p> <p>
 * AbstractclinicServiceTests and its subclasses benefit from the following services provided by the Spring
 * TestContext Framework: </p> <ul> <li><strong>Spring IoC container caching</strong> which spares us unnecessary set up
 * time between test execution.</li> <li><strong>Dependency Injection</strong> of test fixture instances, meaning that
 * we don't need to perform application context lookups. See the use of {@link Autowired @Autowired} on the <code>{@link
 * AbstractClinicServiceTests#clinicService clinicService}</code> instance variable, which uses autowiring <em>by
 * type</em>. <li><strong>Transaction management</strong>, meaning each test method is executed in its own transaction,
 * which is automatically rolled back by default. Thus, even if tests insert or otherwise change database state, there
 * is no need for a teardown or cleanup script. <li> An {@link org.springframework.context.ApplicationContext
 * ApplicationContext} is also inherited and can be used for explicit bean lookup if necessary. </li> </ul>
 *
 * @author Ken Krebs
 * @author Rod Johnson
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Michael Isvy
 * @author Vitaliy Fedoriv
 */
abstract class AbstractClinicServiceTests {

    @Autowired
    protected ClinicService clinicService;

    @Test
    void shouldFindVets() {
        Collection<Vet> vets = this.clinicService.findVets();

        Vet vet = EntityUtils.getById(vets, Vet.class, 3);
        assertThat(vet.getLastName()).isEqualTo("Douglas");
        assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
        assertThat(vet.getSpecialties().get(0).getName()).isEqualTo("dentistry");
        assertThat(vet.getSpecialties().get(1).getName()).isEqualTo("surgery");
    }

    @Test
    void shouldFindVetById() {
        Vet vet = this.clinicService.findVetById(1);
        assertThat(vet.getFirstName()).isEqualTo("James");
        assertThat(vet.getLastName()).isEqualTo("Carter");
    }

    @Test
    @Transactional
    void shouldInsertVet() {
        Collection<Vet> vets = this.clinicService.findAllVets();
        int found = vets.size();

        Vet vet = new Vet();
        vet.setFirstName("John");
        vet.setLastName("Dow");

        this.clinicService.saveVet(vet);
        assertThat(vet.getId().longValue()).isNotEqualTo(0);

        vets = this.clinicService.findAllVets();
        assertThat(vets.size()).isEqualTo(found + 1);
    }

    @Test
    @Transactional
    void shouldUpdateVet() {
        Vet vet = this.clinicService.findVetById(1);
        String oldLastName = vet.getLastName();
        String newLastName = oldLastName + "X";
        vet.setLastName(newLastName);
        this.clinicService.saveVet(vet);
        vet = this.clinicService.findVetById(1);
        assertThat(vet.getLastName()).isEqualTo(newLastName);
    }

    @Test
    @Transactional
    void shouldDeleteVet() {
        Vet vet = this.clinicService.findVetById(1);
        this.clinicService.deleteVet(vet);
        try {
            vet = this.clinicService.findVetById(1);
        } catch (Exception e) {
            vet = null;
        }
        assertThat(vet).isNull();
    }

    @Test
    @Transactional
    void shouldCreateFindUpdateAndDeleteOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Test");
        owner.setLastName("CoverageOwner");
        owner.setAddress("Main 1");
        owner.setCity("Vic");
        owner.setTelephone("1234567890");

        clinicService.saveOwner(owner);
        assertThat(owner.getId()).isNotNull();
        assertThat(clinicService.findOwnerById(owner.getId()).getCity()).isEqualTo("Vic");
        assertThat(clinicService.findOwnerByLastName("CoverageOwner"))
            .extracting(Owner::getId).contains(owner.getId());
        assertThat(clinicService.findAllOwners()).extracting(Owner::getId).contains(owner.getId());

        owner.setCity("Girona");
        clinicService.saveOwner(owner);
        assertThat(clinicService.findOwnerById(owner.getId()).getCity()).isEqualTo("Girona");
        clinicService.deleteOwner(owner);
        assertThat(clinicService.findOwnerById(owner.getId())).isNull();
    }

    @Test
    @Transactional
    void shouldCreateAndUpdatePetAndManageVisit() {
        Owner owner = new Owner();
        owner.setFirstName("Test");
        owner.setLastName("CoveragePet");
        owner.setAddress("Main 1");
        owner.setCity("Vic");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);
        PetType type = clinicService.findPetTypes().iterator().next();
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 5, 6));
        pet.setOwner(owner);
        pet.setType(type);
        clinicService.savePet(pet);

        assertThat(pet.getId()).isNotNull();
        assertThat(clinicService.findPetById(pet.getId()).getName()).isEqualTo("Milo");
        assertThat(clinicService.findAllPets()).extracting(Pet::getId).contains(pet.getId());
        pet.setName("Max");
        clinicService.savePet(pet);
        assertThat(clinicService.findPetById(pet.getId()).getName()).isEqualTo("Max");

        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDate(LocalDate.of(2026, 12, 20));
        visit.setDescription("Check-up");
        clinicService.saveVisit(visit);
        assertThat(visit.getId()).isNotNull();
        assertThat(clinicService.findVisitById(visit.getId()).getDescription()).isEqualTo("Check-up");
        assertThat(clinicService.findVisitsByPetId(pet.getId())).extracting(Visit::getId).contains(visit.getId());
        assertThat(clinicService.findAllVisits()).extracting(Visit::getId).contains(visit.getId());
        visit.setDescription("Vaccination");
        clinicService.saveVisit(visit);
        assertThat(clinicService.findVisitById(visit.getId()).getDescription()).isEqualTo("Vaccination");
        clinicService.deleteVisit(visit);
        assertThat(clinicService.findVisitById(visit.getId())).isNull();

    }

    @Test
    @Transactional
    void shouldCreateFindUpdateAndDeletePetType() {
        PetType type = new PetType();
        type.setName("coverage-type");
        clinicService.savePetType(type);

        assertThat(type.getId()).isNotNull();
        assertThat(clinicService.findPetTypeById(type.getId()).getName()).isEqualTo("coverage-type");
        assertThat(clinicService.findAllPetTypes()).extracting(PetType::getId).contains(type.getId());
        type.setName("coverage-updated");
        clinicService.savePetType(type);
        assertThat(clinicService.findPetTypeById(type.getId()).getName()).isEqualTo("coverage-updated");
        clinicService.deletePetType(type);
        assertThat(clinicService.findPetTypeById(type.getId())).isNull();
    }

    @Test
    @Transactional
    void shouldCreateFindUpdateAndDeleteSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("coverage-specialty");
        clinicService.saveSpecialty(specialty);

        assertThat(specialty.getId()).isNotNull();
        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName()).isEqualTo("coverage-specialty");
        assertThat(clinicService.findAllSpecialties()).extracting(Specialty::getId).contains(specialty.getId());
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("coverage-specialty")))
            .extracting(Specialty::getId).contains(specialty.getId());
        specialty.setName("coverage-updated");
        clinicService.saveSpecialty(specialty);
        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName()).isEqualTo("coverage-updated");
        clinicService.deleteSpecialty(specialty);
        assertThat(clinicService.findSpecialtyById(specialty.getId())).isNull();
    }

    void clearCache() {}
}

/*
 * Copyright 2002-2013 the original author or authors.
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
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.UserService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * <p> Integration test using the jdbc profile.
 *
 * @author Thomas Risberg
 * @author Michael Isvy
 * @see AbstractClinicServiceTests AbstractClinicServiceTests for more details. </p>
 */
@SpringBootTest
@ActiveProfiles({"jdbc", "hsqldb"})
class ClinicServiceJdbcTests extends AbstractClinicServiceTests {

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    @Transactional
    void shouldInsertAndUpdateUserAndRoles() {
        User user = new User();
        user.setUsername("coverage-test-user");
        user.setPassword("initial-test-value");
        user.setEnabled(true);
        user.addRole("OWNER_ADMIN");

        userService.saveUser(user);

        assertThat(jdbc.queryForObject("SELECT enabled FROM users WHERE username = ?", Boolean.class,
            user.getUsername())).isTrue();
        assertThat(jdbc.queryForList("SELECT role FROM roles WHERE username = ?", String.class,
            user.getUsername())).containsExactly("ROLE_OWNER_ADMIN");

        User replacement = new User();
        replacement.setUsername(user.getUsername());
        replacement.setPassword("updated-test-value");
        replacement.setEnabled(false);
        replacement.addRole("VET_ADMIN");
        userService.saveUser(replacement);

        assertThat(jdbc.queryForObject("SELECT enabled FROM users WHERE username = ?", Boolean.class,
            user.getUsername())).isFalse();
        assertThat(jdbc.queryForObject("SELECT password FROM users WHERE username = ?", String.class,
            user.getUsername())).isEqualTo("updated-test-value");
        assertThat(jdbc.queryForList("SELECT role FROM roles WHERE username = ?", String.class,
            user.getUsername())).containsExactly("ROLE_VET_ADMIN");
    }

    @Test
    @Transactional
    void deletingPetTypeRemovesItsPetsAndVisitsButNotOwners() {
        Owner owner = new Owner();
        owner.setFirstName("Test");
        owner.setLastName("CascadeOwner");
        owner.setAddress("Main 1");
        owner.setCity("Vic");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);
        PetType type = new PetType();
        type.setName("cascade-type");
        clinicService.savePetType(type);
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 5, 6));
        pet.setOwner(owner);
        pet.setType(type);
        clinicService.savePet(pet);
        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDescription("Check-up");
        clinicService.saveVisit(visit);

        clinicService.deletePetType(type);

        assertThat(clinicService.findPetTypeById(type.getId())).isNull();
        assertThat(clinicService.findPetById(pet.getId())).isNull();
        assertThat(clinicService.findVisitById(visit.getId())).isNull();
        assertThat(clinicService.findOwnerById(owner.getId())).isNotNull();
    }

    @Test
    @Transactional
    void deletingPetRemovesItsVisitsButNotOwnerOrType() {
        Owner owner = new Owner();
        owner.setFirstName("Test");
        owner.setLastName("DeletePetOwner");
        owner.setAddress("Main 1");
        owner.setCity("Vic");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);
        PetType type = new PetType();
        type.setName("delete-pet-type");
        clinicService.savePetType(type);
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 5, 6));
        pet.setOwner(owner);
        pet.setType(type);
        clinicService.savePet(pet);
        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDescription("Check-up");
        clinicService.saveVisit(visit);

        clinicService.deletePet(clinicService.findPetById(pet.getId()));

        assertThat(clinicService.findPetById(pet.getId())).isNull();
        assertThat(clinicService.findVisitById(visit.getId())).isNull();
        assertThat(clinicService.findOwnerById(owner.getId())).isNotNull();
        assertThat(clinicService.findPetTypeById(type.getId())).isNotNull();
    }
}

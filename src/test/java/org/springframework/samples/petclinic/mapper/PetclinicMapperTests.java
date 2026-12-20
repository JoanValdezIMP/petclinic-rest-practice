package org.springframework.samples.petclinic.mapper;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.rest.dto.RoleDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.rest.dto.VetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PetclinicMapperTests {
    private final VisitMapper visitMapper = new VisitMapperImpl();
    private final PetMapper petMapper = new PetMapperImpl();
    private final OwnerMapper ownerMapper = new OwnerMapperImpl();

    @BeforeEach
    void connectMappers() {
        ReflectionTestUtils.setField(petMapper, "visitMapper", visitMapper);
        ReflectionTestUtils.setField(ownerMapper, "petMapper", petMapper);
    }

    @Test
    void ownerWithPetAndVisitMapsIdsAndFieldsBothWays() {
        Owner owner = new Owner();
        owner.setId(7);
        owner.setFirstName("Ana");
        owner.setLastName("Garcia");
        owner.setCity("Vic");
        owner.setAddress("Main 1");
        owner.setTelephone("1234567890");
        PetType type = new PetType();
        type.setId(2);
        type.setName("dog");
        Pet pet = new Pet();
        pet.setId(8);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 5, 6));
        pet.setType(type);
        owner.addPet(pet);
        Visit visit = new Visit();
        visit.setId(9);
        visit.setDate(LocalDate.of(2026, 12, 20));
        visit.setDescription("Check-up");
        pet.addVisit(visit);

        OwnerDto dto = ownerMapper.toOwnerDto(owner);

        assertEquals(7, dto.getId());
        assertEquals("Ana", dto.getFirstName());
        assertEquals("Garcia", dto.getLastName());
        assertEquals("Main 1", dto.getAddress());
        assertEquals("Vic", dto.getCity());
        PetDto petDto = dto.getPets().get(0);
        assertEquals(8, petDto.getId());
        assertEquals(7, petDto.getOwnerId());
        assertEquals("Milo", petDto.getName());
        assertEquals("dog", petDto.getType().getName());
        VisitDto visitDto = petDto.getVisits().get(0);
        assertEquals(9, visitDto.getId());
        assertEquals(8, visitDto.getPetId());
        assertEquals("Check-up", visitDto.getDescription());

        Owner mappedBack = ownerMapper.toOwner(dto);
        Pet mappedPet = mappedBack.getPets().get(0);
        assertEquals(owner.getId(), mappedBack.getId());
        assertEquals("Ana", mappedBack.getFirstName());
        assertEquals("Garcia", mappedBack.getLastName());
        assertEquals("Main 1", mappedBack.getAddress());
        assertEquals("Vic", mappedBack.getCity());
        assertEquals(owner.getTelephone(), mappedBack.getTelephone());
        assertEquals(8, mappedPet.getId());
        assertEquals("Milo", mappedPet.getName());
        assertEquals(pet.getBirthDate(), mappedPet.getBirthDate());
        assertEquals(7, mappedPet.getOwner().getId());
        assertEquals(2, mappedPet.getType().getId());
        assertEquals(8, mappedPet.getVisits().get(0).getPet().getId());
        assertEquals(visit.getDate(), mappedPet.getVisits().get(0).getDate());
    }

    @Test
    void creationFieldsMapWithoutInventingIdentifiersOrRelationships() {
        OwnerFieldsDto ownerFields = new OwnerFieldsDto("Ana", "Garcia", "Main 1", "Vic", "1234567890");
        PetTypeDto type = new PetTypeDto();
        type.setId(2);
        type.setName("dog");
        PetFieldsDto petFields = new PetFieldsDto("Milo", LocalDate.of(2020, 5, 6), type);
        VisitFieldsDto visitFields = new VisitFieldsDto();
        // Fecha pasada, distinta del valor por defecto de Visit (hoy).
        visitFields.setDate(LocalDate.of(2019, 3, 4));
        visitFields.setDescription("Check-up");

        Owner owner = ownerMapper.toOwner(ownerFields);
        Pet pet = petMapper.toPet(petFields);
        Visit visit = visitMapper.toVisit(visitFields);

        assertNull(owner.getId());
        assertEquals("Ana", owner.getFirstName());
        assertEquals("Garcia", owner.getLastName());
        assertEquals("Main 1", owner.getAddress());
        assertEquals("Vic", owner.getCity());
        assertEquals("1234567890", owner.getTelephone());
        assertNull(pet.getId());
        assertEquals("Milo", pet.getName());
        assertEquals(LocalDate.of(2020, 5, 6), pet.getBirthDate());
        assertNull(pet.getOwner());
        assertEquals(2, pet.getType().getId());
        assertNull(visit.getId());
        assertNull(visit.getPet());
        assertEquals(LocalDate.of(2019, 3, 4), visit.getDate());
        assertEquals("Check-up", visit.getDescription());
    }

    @Test
    void mappingNullObjectsAndCollectionsReturnsNull() {
        assertNull(ownerMapper.toOwnerDto(null));
        assertNull(ownerMapper.toOwner((OwnerDto) null));
        assertNull(petMapper.toPetDto(null));
        assertNull(petMapper.toPet((PetDto) null));
        assertNull(visitMapper.toVisitDto(null));
        assertNull(visitMapper.toVisit((VisitDto) null));
        assertNull(ownerMapper.toOwnerDtoCollection(null));
        assertNull(petMapper.toPetsDto(null));
        assertNull(visitMapper.toVisitsDto(null));
    }

    @Test
    void mappingCollectionsPreservesTheirMembers() {
        Owner owner = new Owner();
        owner.setId(7);
        owner.setFirstName("Ana");
        Pet pet = new Pet();
        pet.setId(8);
        pet.setName("Milo");
        owner.addPet(pet);

        List<OwnerDto> dtos = ownerMapper.toOwnerDtoCollection(List.of(owner));

        assertEquals(1, dtos.size());
        assertEquals(7, dtos.get(0).getId());
        assertEquals(8, dtos.get(0).getPets().get(0).getId());
        assertEquals(1, ownerMapper.toOwners(dtos).size());
        assertEquals(1, petMapper.toPets(petMapper.toPetsDto(List.of(pet))).size());
    }

    @Test
    void userAndRolesMapBothWays() {
        User user = new User();
        user.setUsername("test-user");
        user.setPassword("test-only-value");
        user.setEnabled(true);
        user.addRole("ROLE_OWNER_ADMIN");
        UserMapper mapper = new UserMapperImpl();

        UserDto dto = mapper.toUserDto(user);
        User result = mapper.toUser(dto);

        assertEquals("test-user", dto.getUsername());
        assertEquals("ROLE_OWNER_ADMIN", dto.getRoles().get(0).getName());
        assertEquals(user.getUsername(), result.getUsername());
        assertEquals(user.getPassword(), result.getPassword());
        assertEquals(user.getEnabled(), result.getEnabled());
        assertEquals("ROLE_OWNER_ADMIN", result.getRoles().iterator().next().getName());
        assertEquals(1, mapper.toRoles(dto.getRoles()).size());
        assertEquals(1, mapper.toRoleDtos(user.getRoles()).size());
    }

    @Test
    void userMapperAcceptsMissingValues() {
        UserMapper mapper = new UserMapperImpl();
        assertNull(mapper.toUser(null));
        assertNull(mapper.toUserDto(null));
        assertNull(mapper.toRole((RoleDto) null));
        assertNull(mapper.toRoleDto((Role) null));
        assertNull(mapper.toRoles(null));
        assertNull(mapper.toRoleDtos(null));
    }

    @Test
    void petTypeMapperPreservesIdAndNameAndIgnoresIdForCreation() {
        PetTypeMapper mapper = new PetTypeMapperImpl();
        PetType type = new PetType();
        type.setId(3);
        type.setName("dog");

        PetTypeDto dto = mapper.toPetTypeDto(type);
        PetType restored = mapper.toPetType(dto);
        PetType created = mapper.toPetType(new PetTypeFieldsDto("cat"));

        assertEquals(3, dto.getId());
        assertEquals("dog", restored.getName());
        assertEquals(3, restored.getId());
        assertEquals("dog", mapper.toPetTypeFieldsDto(type).getName());
        assertEquals("cat", created.getName());
        assertNull(created.getId());
        assertEquals(1, mapper.toPetTypeDtos(List.of(type)).size());
        assertNull(mapper.toPetTypeDto(null));
        assertNull(mapper.toPetTypeDtos(null));
    }

    @Test
    void specialtyMapperPreservesValuesAcrossCollections() {
        SpecialtyMapper mapper = new SpecialtyMapperImpl();
        Specialty specialty = new Specialty();
        specialty.setId(4);
        specialty.setName("surgery");

        SpecialtyDto dto = mapper.toSpecialtyDto(specialty);
        Specialty restored = mapper.toSpecialty(dto);

        assertEquals(4, restored.getId());
        assertEquals("surgery", restored.getName());
        assertEquals(1, mapper.toSpecialtyDtos(List.of(specialty)).size());
        assertEquals(1, mapper.toSpecialtys(List.of(dto)).size());
        assertNull(mapper.toSpecialtyDto(null));
        assertNull(mapper.toSpecialty(null));
        assertNull(mapper.toSpecialtyDtos(null));
        assertNull(mapper.toSpecialtys(null));
    }

    @Test
    void vetMapperPreservesSpecialtiesAndCreationFields() {
        VetMapper mapper = new VetMapperImpl();
        ReflectionTestUtils.setField(mapper, "specialtyMapper", new SpecialtyMapperImpl());
        Specialty specialty = new Specialty();
        specialty.setId(4);
        specialty.setName("surgery");
        Vet vet = new Vet();
        vet.setId(6);
        vet.setFirstName("Ana");
        vet.setLastName("Garcia");
        vet.addSpecialty(specialty);

        VetDto dto = mapper.toVetDto(vet);
        Vet restored = mapper.toVet(dto);
        Vet created = mapper.toVet(new VetFieldsDto("Ana", "Garcia", dto.getSpecialties()));

        assertEquals(6, restored.getId());
        assertEquals("Ana", restored.getFirstName());
        assertEquals("surgery", restored.getSpecialties().get(0).getName());
        assertNull(created.getId());
        assertEquals(4, created.getSpecialties().get(0).getId());
        assertEquals(1, mapper.toVetDtos(List.of(vet)).size());
        assertNull(mapper.toVetDto(null));
        assertNull(mapper.toVet((VetDto) null));
        assertNull(mapper.toVetDtos(null));
    }
}

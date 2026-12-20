package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OwnerRestControllerUnitTests {

    @Mock
    private ClinicService clinicService;

    @Mock
    private OwnerMapper ownerMapper;

    @Mock
    private PetMapper petMapper;

    @Mock
    private VisitMapper visitMapper;

    @InjectMocks
    private OwnerRestController controller;

    @Test
    void listOwnersWithoutFilterReturnsNotFoundForEmptyResults() {
        when(clinicService.findAllOwners()).thenReturn(List.of());

        ResponseEntity<List<OwnerDto>> result = controller.listOwners(null);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        verifyNoInteractions(ownerMapper);
        verify(clinicService, never()).findOwnerByLastName(anyString());
    }

    @Test
    void listOwnersFiltersByLastNameAndMapsResults() {
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        List<Owner> owners = List.of(owner);
        List<OwnerDto> dtos = List.of(dto);
        when(clinicService.findOwnerByLastName("Garcia")).thenReturn(owners);
        when(ownerMapper.toOwnerDtoCollection(owners)).thenReturn(dtos);

        ResponseEntity<List<OwnerDto>> result = controller.listOwners("Garcia");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dtos, result.getBody());
        verify(clinicService, never()).findAllOwners();
    }

    @Test
    void getOwnerReturnsNotFoundWhenOwnerDoesNotExist() {
        when(clinicService.findOwnerById(99)).thenReturn(null);

        ResponseEntity<OwnerDto> result = controller.getOwner(99);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertNull(result.getBody());
        verifyNoInteractions(ownerMapper);
    }

    @Test
    void getOwnerReturnsMappedOwnerWhenFound() {
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);

        ResponseEntity<OwnerDto> result = controller.getOwner(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dto, result.getBody());
    }

    @Test
    void addOwnerReturnsLocationOfSavedOwner() {
        OwnerFieldsDto fields = new OwnerFieldsDto();
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        when(ownerMapper.toOwner(fields)).thenReturn(owner);
        doAnswer(invocation -> {
            owner.setId(17);
            return null;
        }).when(clinicService).saveOwner(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);

        ResponseEntity<OwnerDto> result = controller.addOwner(fields);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(URI.create("/api/owners/17"), result.getHeaders().getLocation());
        assertSame(dto, result.getBody());
        verify(clinicService).saveOwner(owner);
    }

    @Test
    void updateOwnerDoesNotSaveWhenOwnerDoesNotExist() {
        when(clinicService.findOwnerById(99)).thenReturn(null);

        ResponseEntity<OwnerDto> result = controller.updateOwner(99, new OwnerFieldsDto());

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        verify(clinicService, never()).saveOwner(any());
        verifyNoInteractions(ownerMapper);
    }

    @Test
    void updateOwnerCopiesFieldsAndSavesExistingOwner() {
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        OwnerFieldsDto fields = new OwnerFieldsDto("Ana", "Garcia", "Main 1", "Vic", "1234567890");
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);

        ResponseEntity<OwnerDto> result = controller.updateOwner(1, fields);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertSame(dto, result.getBody());
        assertEquals("Ana", owner.getFirstName());
        assertEquals("Garcia", owner.getLastName());
        assertEquals("Main 1", owner.getAddress());
        assertEquals("Vic", owner.getCity());
        assertEquals("1234567890", owner.getTelephone());
        verify(clinicService).saveOwner(owner);
    }

    @Test
    void deleteOwnerDoesNotDeleteWhenOwnerDoesNotExist() {
        when(clinicService.findOwnerById(99)).thenReturn(null);

        ResponseEntity<OwnerDto> result = controller.deleteOwner(99);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        verify(clinicService, never()).deleteOwner(any());
    }

    @Test
    void deleteOwnerDeletesExistingOwner() {
        Owner owner = new Owner();
        when(clinicService.findOwnerById(1)).thenReturn(owner);

        ResponseEntity<OwnerDto> result = controller.deleteOwner(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(clinicService).deleteOwner(owner);
    }

    @Test
    void getOwnersPetReturnsOnlyAPetBelongingToThatOwner() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(2);
        owner.addPet(pet);
        PetDto dto = new PetDto();
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(petMapper.toPetDto(pet)).thenReturn(dto);

        ResponseEntity<PetDto> found = controller.getOwnersPet(1, 2);
        ResponseEntity<PetDto> missing = controller.getOwnersPet(1, 3);

        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(petMapper).toPetDto(pet);
    }

    @Test
    void addPetAssignsOwnerAndReturnsSavedPetLocation() {
        PetFieldsDto fields = new PetFieldsDto();
        Pet pet = new Pet();
        PetType type = new PetType();
        type.setId(3);
        type.setName("client-supplied");
        pet.setType(type);
        PetDto dto = new PetDto();
        when(petMapper.toPet(fields)).thenReturn(pet);
        doAnswer(invocation -> {
            pet.setId(8);
            return null;
        }).when(clinicService).savePet(pet);
        when(petMapper.toPetDto(pet)).thenReturn(dto);

        ResponseEntity<PetDto> result = controller.addPetToOwner(7, fields);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(URI.create("/api/pets/8"), result.getHeaders().getLocation());
        assertSame(dto, result.getBody());
        assertEquals(7, pet.getOwner().getId());
        assertNull(pet.getType().getName());
        verify(clinicService).savePet(pet);
    }

    @Test
    void updateOwnersPetDoesNotLookUpOrSavePetWhenOwnerMissing() {
        when(clinicService.findOwnerById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND,
            controller.updateOwnersPet(99, 2, new PetFieldsDto()).getStatusCode());
        verify(clinicService, never()).findPetById(anyInt());
        verify(clinicService, never()).savePet(any());
    }

    @Test
    void updateOwnersPetDoesNotSaveWhenPetMissing() {
        when(clinicService.findOwnerById(1)).thenReturn(new Owner());
        when(clinicService.findPetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND,
            controller.updateOwnersPet(1, 99, new PetFieldsDto()).getStatusCode());
        verify(clinicService, never()).savePet(any());
    }

    @Test
    void updateOwnersPetCopiesFieldsAndSaves() {
        Pet pet = new Pet();
        PetType type = new PetType();
        PetTypeDto typeDto = new PetTypeDto();
        PetFieldsDto fields = new PetFieldsDto("Milo", LocalDate.of(2020, 5, 6), typeDto);
        when(clinicService.findOwnerById(1)).thenReturn(new Owner());
        when(clinicService.findPetById(2)).thenReturn(pet);
        when(petMapper.toPetType(typeDto)).thenReturn(type);

        assertEquals(HttpStatus.NO_CONTENT, controller.updateOwnersPet(1, 2, fields).getStatusCode());
        assertEquals("Milo", pet.getName());
        assertEquals(fields.getBirthDate(), pet.getBirthDate());
        assertSame(type, pet.getType());
        verify(clinicService).savePet(pet);
    }

    @Test
    void addVisitAssignsPetAndReturnsSavedVisitLocation() {
        VisitFieldsDto fields = new VisitFieldsDto();
        Visit visit = new Visit();
        VisitDto dto = new VisitDto();
        when(visitMapper.toVisit(fields)).thenReturn(visit);
        doAnswer(invocation -> {
            visit.setId(9);
            return null;
        }).when(clinicService).saveVisit(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(dto);

        ResponseEntity<VisitDto> result = controller.addVisitToOwner(1, 2, fields);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(URI.create("/api/visits/9"), result.getHeaders().getLocation());
        assertSame(dto, result.getBody());
        assertEquals(2, visit.getPet().getId());
        verify(clinicService).saveVisit(visit);
    }
}

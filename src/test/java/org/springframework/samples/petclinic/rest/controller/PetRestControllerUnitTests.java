package org.springframework.samples.petclinic.rest.controller;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PetRestControllerUnitTests {
    @Mock
    private ClinicService service;
    @Mock
    private PetMapper mapper;
    @InjectMocks
    private PetRestController controller;

    @Test
    void missingPetReturnsNotFound() {
        when(service.findPetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.getPet(99).getStatusCode());
        verify(mapper).toPetDto(null);
    }

    @Test
    void existingPetReturnsMappedValue() {
        Pet pet = new Pet();
        PetDto dto = new PetDto();
        when(service.findPetById(1)).thenReturn(pet);
        when(mapper.toPetDto(pet)).thenReturn(dto);

        ResponseEntity<PetDto> result = controller.getPet(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dto, result.getBody());
    }

    @Test
    void emptyListReturnsNotFound() {
        when(service.findAllPets()).thenReturn(List.of());
        when(mapper.toPetsDto(List.of())).thenReturn(List.of());

        assertEquals(HttpStatus.NOT_FOUND, controller.listPets().getStatusCode());
    }

    @Test
    void listReturnsMappedPets() {
        Pet pet = new Pet();
        PetDto dto = new PetDto();
        when(service.findAllPets()).thenReturn(List.of(pet));
        when(mapper.toPetsDto(List.of(pet))).thenReturn(List.of(dto));

        ResponseEntity<List<PetDto>> result = controller.listPets();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(List.of(dto), result.getBody());
    }

    @Test
    void updateMissingPetDoesNotSave() {
        when(service.findPetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.updatePet(99, new PetDto()).getStatusCode());
        verify(service, never()).savePet(any());
    }

    @Test
    void updateExistingPetCopiesFieldsAndSaves() {
        Pet pet = new Pet();
        PetType type = new PetType();
        PetTypeDto typeDto = new PetTypeDto();
        PetDto input = new PetDto();
        input.setName("Milo");
        input.setBirthDate(LocalDate.of(2020, 5, 6));
        input.setType(typeDto);
        PetDto output = new PetDto();
        when(service.findPetById(1)).thenReturn(pet);
        when(mapper.toPetType(typeDto)).thenReturn(type);
        when(mapper.toPetDto(pet)).thenReturn(output);

        ResponseEntity<PetDto> result = controller.updatePet(1, input);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertSame(output, result.getBody());
        assertEquals("Milo", pet.getName());
        assertEquals(input.getBirthDate(), pet.getBirthDate());
        assertSame(type, pet.getType());
        verify(service).savePet(pet);
    }

    @Test
    void deleteMissingPetDoesNotDelete() {
        when(service.findPetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.deletePet(99).getStatusCode());
        verify(service, never()).deletePet(any());
    }

    @Test
    void deleteExistingPetReturnsNoContent() {
        Pet pet = new Pet();
        when(service.findPetById(1)).thenReturn(pet);

        assertEquals(HttpStatus.NO_CONTENT, controller.deletePet(1).getStatusCode());
        verify(service).deletePet(pet);
    }
}

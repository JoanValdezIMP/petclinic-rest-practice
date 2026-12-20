package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.PetTypeMapper;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;

import java.net.URI;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PetTypeRestControllerUnitTests {

    @Mock
    private ClinicService clinicService;
    @Mock
    private PetTypeMapper petTypeMapper;
    @InjectMocks
    private PetTypeRestController controller;

    @Test
    void emptyListReturnsNotFoundWithoutMapping() {
        when(clinicService.findAllPetTypes()).thenReturn(List.of());

        assertEquals(HttpStatus.NOT_FOUND, controller.listPetTypes().getStatusCode());
        verifyNoInteractions(petTypeMapper);
    }

    @Test
    void listReturnsMappedPetTypes() {
        PetType type = new PetType();
        PetTypeDto dto = new PetTypeDto();
        when(clinicService.findAllPetTypes()).thenReturn(List.of(type));
        when(petTypeMapper.toPetTypeDtos(List.of(type))).thenReturn(List.of(dto));

        ResponseEntity<List<PetTypeDto>> response = controller.listPetTypes();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(dto), response.getBody());
    }

    @Test
    void missingPetTypeReturnsNotFoundWithoutMapping() {
        when(clinicService.findPetTypeById(99)).thenReturn(null);

        ResponseEntity<PetTypeDto> response = controller.getPetType(99);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verifyNoInteractions(petTypeMapper);
    }

    @Test
    void existingPetTypeReturnsMappedValue() {
        PetType type = new PetType();
        PetTypeDto dto = new PetTypeDto();
        when(clinicService.findPetTypeById(1)).thenReturn(type);
        when(petTypeMapper.toPetTypeDto(type)).thenReturn(dto);

        ResponseEntity<PetTypeDto> response = controller.getPetType(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
    }

    @Test
    void creationReturnsLocationOfSavedPetType() {
        PetTypeFieldsDto fields = new PetTypeFieldsDto();
        PetType type = new PetType();
        PetTypeDto dto = new PetTypeDto();
        when(petTypeMapper.toPetType(fields)).thenReturn(type);
        doAnswer(invocation -> {
            type.setId(12);
            return null;
        }).when(clinicService).savePetType(type);
        when(petTypeMapper.toPetTypeDto(type)).thenReturn(dto);

        ResponseEntity<PetTypeDto> response = controller.addPetType(fields);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(URI.create("/api/pettypes/12"), response.getHeaders().getLocation());
        assertSame(dto, response.getBody());
        verify(clinicService).savePetType(type);
    }

    @Test
    void updateMissingPetTypeDoesNotSave() {
        when(clinicService.findPetTypeById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.updatePetType(99, new PetTypeDto()).getStatusCode());
        verify(clinicService, never()).savePetType(any());
    }

    @Test
    void updateChangesNameOfExistingPetType() {
        PetType type = new PetType();
        type.setName("old");
        PetTypeDto fields = new PetTypeDto();
        fields.setName("cat");
        PetTypeDto result = new PetTypeDto();
        when(clinicService.findPetTypeById(1)).thenReturn(type);
        when(petTypeMapper.toPetTypeDto(type)).thenReturn(result);

        ResponseEntity<PetTypeDto> response = controller.updatePetType(1, fields);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertEquals("cat", type.getName());
        assertSame(result, response.getBody());
        verify(clinicService).savePetType(type);
    }

    @Test
    void deleteMissingPetTypeDoesNotDelete() {
        when(clinicService.findPetTypeById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.deletePetType(99).getStatusCode());
        verify(clinicService, never()).deletePetType(any());
    }

    @Test
    void deleteExistingPetTypeReturnsNoContent() {
        PetType type = new PetType();
        when(clinicService.findPetTypeById(1)).thenReturn(type);

        assertEquals(HttpStatus.NO_CONTENT, controller.deletePetType(1).getStatusCode());
        verify(clinicService).deletePetType(type);
    }
}

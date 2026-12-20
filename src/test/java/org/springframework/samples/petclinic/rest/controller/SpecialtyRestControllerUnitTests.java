package org.springframework.samples.petclinic.rest.controller;

import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SpecialtyRestControllerUnitTests {
    @Mock
    private ClinicService service;
    @Mock
    private SpecialtyMapper mapper;
    @InjectMocks
    private SpecialtyRestController controller;

    @Test
    void emptyListReturnsNotFound() {
        when(service.findAllSpecialties()).thenReturn(List.of());
        when(mapper.toSpecialtyDtos(List.of())).thenReturn(List.of());

        assertEquals(HttpStatus.NOT_FOUND, controller.listSpecialties().getStatusCode());
    }

    @Test
    void listReturnsMappedSpecialties() {
        Specialty specialty = new Specialty();
        SpecialtyDto dto = new SpecialtyDto();
        when(service.findAllSpecialties()).thenReturn(List.of(specialty));
        when(mapper.toSpecialtyDtos(List.of(specialty))).thenReturn(List.of(dto));

        ResponseEntity<List<SpecialtyDto>> result = controller.listSpecialties();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(List.of(dto), result.getBody());
    }

    @Test
    void missingSpecialtyReturnsNotFound() {
        when(service.findSpecialtyById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.getSpecialty(99).getStatusCode());
        verify(mapper, never()).toSpecialtyDto(any());
    }

    @Test
    void existingSpecialtyReturnsMappedValue() {
        Specialty specialty = new Specialty();
        SpecialtyDto dto = new SpecialtyDto();
        when(service.findSpecialtyById(1)).thenReturn(specialty);
        when(mapper.toSpecialtyDto(specialty)).thenReturn(dto);

        ResponseEntity<SpecialtyDto> result = controller.getSpecialty(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dto, result.getBody());
    }

    @Test
    void createReturnsSavedSpecialtyLocation() {
        SpecialtyDto input = new SpecialtyDto();
        SpecialtyDto output = new SpecialtyDto();
        Specialty specialty = new Specialty();
        when(mapper.toSpecialty(input)).thenReturn(specialty);
        doAnswer(invocation -> {
            specialty.setId(42);
            return null;
        }).when(service).saveSpecialty(specialty);
        when(mapper.toSpecialtyDto(specialty)).thenReturn(output);

        ResponseEntity<SpecialtyDto> result = controller.addSpecialty(input);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(URI.create("/api/specialties/42"), result.getHeaders().getLocation());
        assertSame(output, result.getBody());
        verify(service).saveSpecialty(specialty);
    }

    @Test
    void updateMissingSpecialtyDoesNotSave() {
        when(service.findSpecialtyById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.updateSpecialty(99, new SpecialtyDto()).getStatusCode());
        verify(service, never()).saveSpecialty(any());
    }

    @Test
    void updateExistingSpecialtyChangesName() {
        Specialty specialty = new Specialty();
        SpecialtyDto input = new SpecialtyDto();
        input.setName("surgery");
        SpecialtyDto output = new SpecialtyDto();
        when(service.findSpecialtyById(1)).thenReturn(specialty);
        when(mapper.toSpecialtyDto(specialty)).thenReturn(output);

        ResponseEntity<SpecialtyDto> result = controller.updateSpecialty(1, input);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertEquals("surgery", specialty.getName());
        assertSame(output, result.getBody());
        verify(service).saveSpecialty(specialty);
    }

    @Test
    void deleteMissingSpecialtyDoesNotDelete() {
        when(service.findSpecialtyById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.deleteSpecialty(99).getStatusCode());
        verify(service, never()).deleteSpecialty(any());
    }

    @Test
    void deleteExistingSpecialtyReturnsNoContent() {
        Specialty specialty = new Specialty();
        when(service.findSpecialtyById(1)).thenReturn(specialty);

        assertEquals(HttpStatus.NO_CONTENT, controller.deleteSpecialty(1).getStatusCode());
        verify(service).deleteSpecialty(specialty);
    }
}

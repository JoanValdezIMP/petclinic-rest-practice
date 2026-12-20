package org.springframework.samples.petclinic.rest.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VisitRestControllerUnitTests {
    @Mock
    private ClinicService service;
    @Mock
    private VisitMapper mapper;
    @InjectMocks
    private VisitRestController controller;

    @Test
    void emptyListReturnsNotFound() {
        when(service.findAllVisits()).thenReturn(List.of());

        assertEquals(HttpStatus.NOT_FOUND, controller.listVisits().getStatusCode());
        verifyNoInteractions(mapper);
    }

    @Test
    void listReturnsMappedVisits() {
        Visit visit = new Visit();
        VisitDto dto = new VisitDto();
        when(service.findAllVisits()).thenReturn(List.of(visit));
        when(mapper.toVisitsDto(List.of(visit))).thenReturn(List.of(dto));

        ResponseEntity<List<VisitDto>> result = controller.listVisits();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(List.of(dto), result.getBody());
    }

    @Test
    void missingVisitReturnsNotFound() {
        when(service.findVisitById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.getVisit(99).getStatusCode());
        verifyNoInteractions(mapper);
    }

    @Test
    void existingVisitReturnsMappedValue() {
        Visit visit = new Visit();
        VisitDto dto = new VisitDto();
        when(service.findVisitById(1)).thenReturn(visit);
        when(mapper.toVisitDto(visit)).thenReturn(dto);

        ResponseEntity<VisitDto> result = controller.getVisit(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dto, result.getBody());
    }

    @Test
    void createReturnsSavedVisitLocation() {
        VisitDto input = new VisitDto();
        VisitDto output = new VisitDto();
        Visit visit = new Visit();
        when(mapper.toVisit(input)).thenReturn(visit);
        doAnswer(invocation -> {
            visit.setId(42);
            return null;
        }).when(service).saveVisit(visit);
        when(mapper.toVisitDto(visit)).thenReturn(output);

        ResponseEntity<VisitDto> result = controller.addVisit(input);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(URI.create("/api/visits/42"), result.getHeaders().getLocation());
        assertSame(output, result.getBody());
        verify(service).saveVisit(visit);
    }

    @Test
    void updateMissingVisitDoesNotSave() {
        when(service.findVisitById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.updateVisit(99, new VisitFieldsDto()).getStatusCode());
        verify(service, never()).saveVisit(any());
    }

    @Test
    void updateExistingVisitCopiesDateAndDescription() {
        Visit visit = new Visit();
        VisitFieldsDto input = new VisitFieldsDto();
        // Fecha pasada: Visit se inicializa con la fecha actual (mutante PIT superviviente).
        input.setDate(LocalDate.of(2019, 3, 4));
        input.setDescription("Check-up");
        VisitDto output = new VisitDto();
        when(service.findVisitById(1)).thenReturn(visit);
        when(mapper.toVisitDto(visit)).thenReturn(output);

        ResponseEntity<VisitDto> result = controller.updateVisit(1, input);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertSame(output, result.getBody());
        assertEquals(input.getDate(), visit.getDate());
        assertEquals("Check-up", visit.getDescription());
        verify(service).saveVisit(visit);
    }

    @Test
    void deleteMissingVisitDoesNotDelete() {
        when(service.findVisitById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.deleteVisit(99).getStatusCode());
        verify(service, never()).deleteVisit(any());
    }

    @Test
    void deleteExistingVisitReturnsNoContent() {
        Visit visit = new Visit();
        when(service.findVisitById(1)).thenReturn(visit);

        assertEquals(HttpStatus.NO_CONTENT, controller.deleteVisit(1).getStatusCode());
        verify(service).deleteVisit(visit);
    }
}

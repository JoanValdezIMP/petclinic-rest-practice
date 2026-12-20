package org.springframework.samples.petclinic.rest.controller;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.mapper.VetMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de VetRestController: el controlador se invoca directamente
 * con servicio y mapeadores simulados (sin HTTP ni seguridad de Spring).
 */
@ExtendWith(MockitoExtension.class)
class VetRestControllerUnitTests {

    @Mock
    private ClinicService service;
    @Mock
    private VetMapper vetMapper;
    @Mock
    private SpecialtyMapper specialtyMapper;

    private VetRestController controller;

    @BeforeEach
    void setUp() {
        controller = new VetRestController(service, vetMapper, specialtyMapper);
    }

    private static Specialty specialty(int id, String name) {
        Specialty specialty = new Specialty();
        specialty.setId(id);
        specialty.setName(name);
        return specialty;
    }

    @Test
    void listWithoutVetsReturnsNotFound() {
        when(service.findAllVets()).thenReturn(List.of());
        when(vetMapper.toVetDtos(List.of())).thenReturn(List.of());

        assertEquals(HttpStatus.NOT_FOUND, controller.listVets().getStatusCode());
    }

    @Test
    void listWithVetsReturnsMappedVets() {
        Vet vet = new Vet();
        VetDto dto = new VetDto();
        when(service.findAllVets()).thenReturn(List.of(vet));
        when(vetMapper.toVetDtos(List.of(vet))).thenReturn(List.of(dto));

        ResponseEntity<List<VetDto>> result = controller.listVets();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(List.of(dto), result.getBody());
    }

    @Test
    void getMissingVetReturnsNotFoundWithoutMapping() {
        when(service.findVetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.getVet(99).getStatusCode());
        verify(vetMapper, never()).toVetDto(any());
    }

    @Test
    void getExistingVetReturnsMappedVet() {
        Vet vet = new Vet();
        VetDto dto = new VetDto();
        when(service.findVetById(1)).thenReturn(vet);
        when(vetMapper.toVetDto(vet)).thenReturn(dto);

        ResponseEntity<VetDto> result = controller.getVet(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(dto, result.getBody());
    }

    @Test
    void addVetWithoutSpecialtiesSavesAndReturnsLocation() {
        VetDto input = new VetDto();
        Vet vet = new Vet();
        vet.setId(12);
        when(vetMapper.toVet(input)).thenReturn(vet);

        ResponseEntity<VetDto> result = controller.addVet(input);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals("/api/vets/12", result.getHeaders().getLocation().toString());
        verify(service, never()).findSpecialtiesByNameIn(any());
        verify(service).saveVet(vet);
    }

    @Test
    void addVetReplacesSpecialtiesWithStoredOnes() {
        VetDto input = new VetDto();
        Vet vet = new Vet();
        vet.addSpecialty(specialty(0, "surgery"));
        Specialty stored = specialty(3, "surgery");
        when(vetMapper.toVet(input)).thenReturn(vet);
        when(service.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(List.of(stored));

        controller.addVet(input);

        // Riesgo: guardar especialidades sin ID crearia duplicados en lugar de enlazar las existentes.
        assertEquals(List.of(stored), vet.getSpecialties());
        verify(service).saveVet(vet);
    }

    @Test
    void updateMissingVetDoesNotSave() {
        when(service.findVetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.updateVet(99, new VetDto()).getStatusCode());
        verify(service, never()).saveVet(any());
    }

    @Test
    void updateVetCopiesNamesAndResolvesSpecialties() {
        Vet current = new Vet();
        current.setFirstName("Old");
        current.setLastName("Name");
        current.addSpecialty(specialty(1, "dentistry"));
        VetDto input = new VetDto();
        input.setFirstName("Ana");
        input.setLastName("Garcia");
        SpecialtyDto radiologyDto = new SpecialtyDto();
        radiologyDto.setName("radiology");
        input.setSpecialties(List.of(radiologyDto));
        Specialty stored = specialty(2, "radiology");
        when(service.findVetById(1)).thenReturn(current);
        when(specialtyMapper.toSpecialtys(input.getSpecialties())).thenReturn(List.of(specialty(0, "radiology")));
        when(service.findSpecialtiesByNameIn(Set.of("radiology"))).thenReturn(List.of(stored));

        ResponseEntity<VetDto> result = controller.updateVet(1, input);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertEquals("Ana", current.getFirstName());
        assertEquals("Garcia", current.getLastName());
        // La especialidad anterior se elimina y solo queda la guardada en base de datos.
        assertEquals(List.of(stored), current.getSpecialties());
        verify(service).saveVet(current);
    }

    @Test
    void updateVetWithoutSpecialtiesClearsThem() {
        Vet current = new Vet();
        current.addSpecialty(specialty(1, "dentistry"));
        VetDto input = new VetDto();
        input.setSpecialties(List.of());
        when(service.findVetById(1)).thenReturn(current);
        when(specialtyMapper.toSpecialtys(List.of())).thenReturn(List.of());

        controller.updateVet(1, input);

        assertEquals(0, current.getNrOfSpecialties());
        verify(service, never()).findSpecialtiesByNameIn(any());
        verify(service).saveVet(current);
    }

    @Test
    void deleteMissingVetDoesNotDelete() {
        when(service.findVetById(99)).thenReturn(null);

        assertEquals(HttpStatus.NOT_FOUND, controller.deleteVet(99).getStatusCode());
        verify(service, never()).deleteVet(any());
    }

    @Test
    void deleteExistingVetReturnsNoContent() {
        Vet vet = new Vet();
        when(service.findVetById(1)).thenReturn(vet);

        ResponseEntity<VetDto> result = controller.deleteVet(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertNull(result.getBody());
        verify(service).deleteVet(vet);
    }
}

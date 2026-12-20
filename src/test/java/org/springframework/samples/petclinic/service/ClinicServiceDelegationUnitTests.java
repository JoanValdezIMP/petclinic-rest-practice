package org.springframework.samples.petclinic.service;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Comprueba que ClinicServiceImpl delega cada operacion en el repositorio correcto
 * y devuelve exactamente su resultado. Riesgo cubierto: confundir repositorios o
 * perder el resultado (p. ej. devolver null o una coleccion distinta).
 */
@ExtendWith(MockitoExtension.class)
class ClinicServiceDelegationUnitTests {

    @Mock
    private PetRepository petRepository;
    @Mock
    private VetRepository vetRepository;
    @Mock
    private OwnerRepository ownerRepository;
    @Mock
    private VisitRepository visitRepository;
    @Mock
    private SpecialtyRepository specialtyRepository;
    @Mock
    private PetTypeRepository petTypeRepository;

    @InjectMocks
    private ClinicServiceImpl service;

    @Test
    void findersReturnTheRepositoryResult() {
        Pet pet = new Pet();
        Visit visit = new Visit();
        Vet vet = new Vet();
        PetType type = new PetType();
        Specialty specialty = new Specialty();
        when(petRepository.findById(1)).thenReturn(pet);
        when(visitRepository.findById(2)).thenReturn(visit);
        when(vetRepository.findById(3)).thenReturn(vet);
        when(petTypeRepository.findById(4)).thenReturn(type);
        when(specialtyRepository.findById(5)).thenReturn(specialty);

        assertSame(pet, service.findPetById(1));
        assertSame(visit, service.findVisitById(2));
        assertSame(vet, service.findVetById(3));
        assertSame(type, service.findPetTypeById(4));
        assertSame(specialty, service.findSpecialtyById(5));
    }

    @Test
    void missingEntitiesAreReturnedAsNull() {
        when(visitRepository.findById(9)).thenThrow(new EmptyResultDataAccessException(1));
        when(vetRepository.findById(9)).thenThrow(new EmptyResultDataAccessException(1));

        assertNull(service.findVisitById(9));
        assertNull(service.findVetById(9));
    }

    @Test
    void collectionQueriesReturnTheRepositoryCollections() {
        Collection<Pet> pets = List.of(new Pet());
        Collection<Visit> visits = List.of(new Visit());
        Collection<Vet> vets = List.of(new Vet());
        Collection<Owner> owners = List.of(new Owner());
        Collection<PetType> types = List.of(new PetType());
        Collection<Specialty> specialties = List.of(new Specialty());
        List<Specialty> named = List.of(new Specialty());
        List<PetType> petTypes = List.of(new PetType());
        List<Visit> petVisits = List.of(new Visit());
        when(petRepository.findAll()).thenReturn(pets);
        when(visitRepository.findAll()).thenReturn(visits);
        when(vetRepository.findAll()).thenReturn(vets);
        when(ownerRepository.findAll()).thenReturn(owners);
        when(petTypeRepository.findAll()).thenReturn(types);
        when(specialtyRepository.findAll()).thenReturn(specialties);
        when(petRepository.findPetTypes()).thenReturn(petTypes);
        when(ownerRepository.findByLastName("Davis")).thenReturn(owners);
        when(visitRepository.findByPetId(7)).thenReturn(petVisits);
        when(specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(named);

        assertSame(pets, service.findAllPets());
        assertSame(visits, service.findAllVisits());
        assertSame(vets, service.findAllVets());
        assertSame(vets, service.findVets());
        assertSame(owners, service.findAllOwners());
        assertSame(types, service.findAllPetTypes());
        assertSame(specialties, service.findAllSpecialties());
        assertSame(petTypes, service.findPetTypes());
        assertSame(owners, service.findOwnerByLastName("Davis"));
        assertSame(petVisits, service.findVisitsByPetId(7));
        assertSame(named, service.findSpecialtiesByNameIn(Set.of("surgery")));
    }

    @Test
    void writeOperationsUseTheMatchingRepository() {
        Pet pet = new Pet();
        Visit visit = new Visit();
        Vet vet = new Vet();
        Owner owner = new Owner();
        PetType type = new PetType();
        Specialty specialty = new Specialty();

        service.deletePet(pet);
        service.saveVisit(visit);
        service.deleteVisit(visit);
        service.saveVet(vet);
        service.deleteVet(vet);
        service.saveOwner(owner);
        service.deleteOwner(owner);
        service.savePetType(type);
        service.deletePetType(type);
        service.saveSpecialty(specialty);
        service.deleteSpecialty(specialty);

        verify(petRepository).delete(pet);
        verify(visitRepository).save(visit);
        verify(visitRepository).delete(visit);
        verify(vetRepository).save(vet);
        verify(vetRepository).delete(vet);
        verify(ownerRepository).save(owner);
        verify(ownerRepository).delete(owner);
        verify(petTypeRepository).save(type);
        verify(petTypeRepository).delete(type);
        verify(specialtyRepository).save(specialty);
        verify(specialtyRepository).delete(specialty);
    }
}

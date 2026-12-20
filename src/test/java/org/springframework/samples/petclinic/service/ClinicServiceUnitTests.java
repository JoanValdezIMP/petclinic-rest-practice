package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClinicServiceUnitTests {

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
    private ClinicServiceImpl clinicService;

    @Test
    void missingOwnerReportedByJdbcIsReturnedAsNull() {
        when(ownerRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));

        assertNull(clinicService.findOwnerById(99));
    }

    @Test
    void missingPetReportedByJpaIsReturnedAsNull() {
        when(petRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Pet.class, 99));

        assertNull(clinicService.findPetById(99));
    }

    @Test
    void unexpectedDatabaseFailureIsNotMistakenForMissingOwner() {
        DataAccessResourceFailureException failure = new DataAccessResourceFailureException("database unavailable");
        when(ownerRepository.findById(1)).thenThrow(failure);

        assertSame(failure, assertThrows(DataAccessResourceFailureException.class,
            () -> clinicService.findOwnerById(1)));
    }

    @Test
    void foundOwnerIsReturnedUnchanged() {
        Owner owner = new Owner();
        when(ownerRepository.findById(1)).thenReturn(owner);

        assertSame(owner, clinicService.findOwnerById(1));
    }

    @Test
    void savingPetResolvesItsTypeBeforePersisting() {
        PetType selectedType = new PetType();
        selectedType.setId(3);
        PetType storedType = new PetType();
        storedType.setId(3);
        storedType.setName("dog");
        Pet pet = new Pet();
        pet.setType(selectedType);
        when(petTypeRepository.findById(3)).thenReturn(storedType);

        clinicService.savePet(pet);

        assertSame(storedType, pet.getType());
        verify(petRepository).save(pet);
    }

    @Test
    void savingPetDoesNotPersistWhenTypeLookupFails() {
        PetType selectedType = new PetType();
        selectedType.setId(3);
        Pet pet = new Pet();
        pet.setType(selectedType);
        DataAccessResourceFailureException failure = new DataAccessResourceFailureException("database unavailable");
        when(petTypeRepository.findById(3)).thenThrow(failure);

        assertSame(failure, assertThrows(DataAccessResourceFailureException.class, () -> clinicService.savePet(pet)));
        verify(petRepository, never()).save(pet);
    }
}

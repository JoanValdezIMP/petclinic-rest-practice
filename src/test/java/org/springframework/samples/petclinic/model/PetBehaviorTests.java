package org.springframework.samples.petclinic.model;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PetBehaviorTests {
    @Test
    void visitsAreLinkedSortedNewestFirstAndProtectedFromModification() {
        Pet pet = new Pet();
        Visit older = new Visit();
        older.setDate(LocalDate.of(2024, 1, 1));
        Visit newer = new Visit();
        newer.setDate(LocalDate.of(2025, 1, 1));
        pet.addVisit(older);
        pet.addVisit(newer);

        assertSame(pet, older.getPet());
        assertSame(pet, newer.getPet());
        assertEquals(newer, pet.getVisits().get(0));
        assertEquals(older, pet.getVisits().get(1));
        assertThrows(UnsupportedOperationException.class, () -> pet.getVisits().clear());
    }
}

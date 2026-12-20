package org.springframework.samples.petclinic.model;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OwnerBehaviorTests {
    @Test
    void nameLookupIgnoresCaseAndCanExcludeNewPets() {
        Owner owner = new Owner();
        Pet existing = new Pet();
        existing.setId(1);
        existing.setName("Milo");
        Pet newPet = new Pet();
        newPet.setName("Luna");
        owner.addPet(existing);
        owner.addPet(newPet);

        assertSame(existing, owner.getPet("mIlO"));
        assertSame(newPet, owner.getPet("LUNA"));
        assertNull(owner.getPet("luna", true));
        assertSame(existing, owner.getPet("MILO", true));
        assertNull(owner.getPet("unknown"));
        assertSame(owner, existing.getOwner());
    }

    @Test
    void petListIsSortedAndCannotBeModifiedByCaller() {
        Owner owner = new Owner();
        // Varias mascotas en orden inverso: con solo dos, el orden del HashSet podia
        // coincidir por azar y el mutante que elimina la ordenacion sobrevivia.
        List<String> names = List.of("Zelda", "Yoshi", "Max", "Luna", "Coco", "Amber");
        for (String name : names) {
            Pet pet = new Pet();
            pet.setName(name);
            owner.addPet(pet);
        }

        List<String> sorted = owner.getPets().stream().map(Pet::getName).toList();
        assertEquals(List.of("Amber", "Coco", "Luna", "Max", "Yoshi", "Zelda"), sorted);
        assertThrows(UnsupportedOperationException.class, () -> owner.getPets().clear());
    }
}

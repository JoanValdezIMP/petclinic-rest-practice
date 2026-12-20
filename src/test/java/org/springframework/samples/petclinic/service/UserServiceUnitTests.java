package org.springframework.samples.petclinic.service;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserServiceUnitTests {
    @Mock
    private UserRepository repository;
    @InjectMocks
    private UserServiceImpl service;

    @Test
    void rejectsUserWithoutRolesWithoutSaving() {
        User user = new User();

        assertThrows(IllegalArgumentException.class, () -> service.saveUser(user));
        user.setRoles(Set.of());
        assertThrows(IllegalArgumentException.class, () -> service.saveUser(user));
        verify(repository, never()).save(any());
    }

    @Test
    void prefixesRoleAndConnectsItToUserBeforeSaving() {
        User user = new User();
        user.addRole("OWNER_ADMIN");

        service.saveUser(user);

        Role role = user.getRoles().iterator().next();
        assertEquals("ROLE_OWNER_ADMIN", role.getName());
        assertSame(user, role.getUser());
        verify(repository).save(user);
    }

    @Test
    void preservesExistingPrefixAndRoleUser() {
        User user = new User();
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        role.setUser(user);
        user.setRoles(Set.of(role));

        service.saveUser(user);

        assertEquals("ROLE_ADMIN", role.getName());
        assertSame(user, role.getUser());
        verify(repository).save(user);
    }
}

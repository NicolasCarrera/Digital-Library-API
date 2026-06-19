package com.kamina.digitallibrary.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.kamina.digitallibrary.dto.UserRequest;
import com.kamina.digitallibrary.entity.User;
import com.kamina.digitallibrary.exception.ConflictException;
import com.kamina.digitallibrary.exception.NotFoundException;
import com.kamina.digitallibrary.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void findAllReturnsUsers() {
        when(userRepository.findAll()).thenReturn(List.of(user(1, "ana@example.com")));

        var users = userService.findAll();

        assertThat(users).hasSize(1);
        assertThat(users.getFirst().email()).isEqualTo("ana@example.com");
    }

    @Test
    void createThrowsConflictWhenEmailExists() {
        when(userRepository.existsByEmail("ana@example.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(new UserRequest("Ana", "ana@example.com")))
                .isInstanceOf(ConflictException.class)
                .hasMessage("User email already exists: ana@example.com");
    }

    @Test
    void createSavesUserWhenEmailIsUnique() {
        when(userRepository.existsByEmail("ana@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(1);
            return user;
        });

        var response = userService.create(new UserRequest("Ana", "ana@example.com"));

        assertThat(response.id()).isEqualTo(1);
        assertThat(response.nombre()).isEqualTo("Ana");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void updateThrowsConflictWhenEmailBelongsToOtherUser() {
        when(userRepository.findById(1)).thenReturn(Optional.of(user(1, "old@example.com")));
        when(userRepository.existsByEmailAndIdNot("ana@example.com", 1)).thenReturn(true);

        assertThatThrownBy(() -> userService.update(1, new UserRequest("Ana", "ana@example.com")))
                .isInstanceOf(ConflictException.class)
                .hasMessage("User email already exists: ana@example.com");
    }

    @Test
    void findEntityThrowsNotFoundWhenMissing() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.findEntity(99))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("User not found with id 99");
    }

    @Test
    void deleteRemovesExistingUser() {
        User user = user(1, "ana@example.com");
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        userService.delete(1);

        verify(userRepository).delete(user);
    }

    private User user(Integer id, String email) {
        User user = new User();
        user.setId(id);
        user.setNombre("Ana");
        user.setEmail(email);
        return user;
    }
}

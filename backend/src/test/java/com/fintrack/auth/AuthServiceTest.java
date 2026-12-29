package com.fintrack.auth;


import com.fintrack.auth.dto.RegisterRequest;
import com.fintrack.shared.exception.ConflictException;
import com.fintrack.user.Role;
import com.fintrack.user.User;
import com.fintrack.user.UserRepository;
import com.fintrack.user.dto.UserResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;


    @Test
    void cadastroSalvaSenhaComHashEEmailNormalizado() {
        RegisterRequest request = new RegisterRequest("  Kayo Souza  ", "  Kayo@Email.com ", "senha1234");
        when(userRepository.existsByEmail("kayo@email.com")).thenReturn(false);
        when(passwordEncoder.encode("senha1234")).thenReturn("$2a$10$hashSimulado");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserResponse response = authService.register(request);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User savedUser = captor.getValue();

        assertThat(savedUser.getName()).isEqualTo("Kayo Souza");
        assertThat(savedUser.getEmail()).isEqualTo("kayo@email.com");
        assertThat(savedUser.getPasswordHash()).isEqualTo("$2a$10$hashSimulado");
        assertThat(savedUser.getRole()).isEqualTo(Role.ADULT);
        assertThat(response.email()).isEqualTo("kayo@email.com");
        assertThat(response.role()).isEqualTo(Role.ADULT);

    }

    @Test
    void cadastroComEmailRepetidoLancaConflictException() {

        RegisterRequest request = new RegisterRequest("Kayo", "kayo@email.com", "senha1234");
        when(userRepository.existsByEmail("kayo@email.com")).thenReturn(true);

        ConflictException exception = assertThrows(
                ConflictException.class,
                () -> authService.register(request)
        );


        assertThat(exception.getMessage()).isEqualTo("E-mail já cadastrado");
        verify(passwordEncoder, never()).encode(any());
        verify(userRepository, never()).save(any());
    }


}

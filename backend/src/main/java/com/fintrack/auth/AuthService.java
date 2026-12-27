package com.fintrack.auth;


import com.fintrack.auth.dto.RegisterRequest;
import com.fintrack.shared.exception.ConflictException;
import com.fintrack.user.Role;
import com.fintrack.user.User;
import com.fintrack.user.UserRepository;
import com.fintrack.user.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register (RegisterRequest request){

        String email = request.email().trim().toLowerCase();
        if(userRepository.existsByEmail(email)){
            throw new ConflictException("E-mail já cadastrado");
        }

        String hash = passwordEncoder.encode(request.password());
        User user = new User(request.name().trim(), email, hash, Role.ADULT);
        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }

}

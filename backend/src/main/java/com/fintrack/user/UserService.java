package com.fintrack.user;


import com.fintrack.shared.exception.ResourceNotFoundException;
import com.fintrack.user.dto.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly  = true)
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse getProfile(Long userID){
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", userID));
        return UserResponse.from(user);

    }

}

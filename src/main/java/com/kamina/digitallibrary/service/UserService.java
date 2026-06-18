package com.kamina.digitallibrary.service;

import com.kamina.digitallibrary.dto.UserRequest;
import com.kamina.digitallibrary.dto.UserResponse;
import com.kamina.digitallibrary.entity.User;
import com.kamina.digitallibrary.exception.ConflictException;
import com.kamina.digitallibrary.exception.NotFoundException;
import com.kamina.digitallibrary.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Integer id) {
        return UserResponse.from(findEntity(id));
    }

    @Transactional
    public UserResponse create(UserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException("User email already exists: " + request.email());
        }
        User user = new User();
        user.setNombre(request.nombre());
        user.setEmail(request.email());
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public UserResponse update(Integer id, UserRequest request) {
        User user = findEntity(id);
        if (userRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new ConflictException("User email already exists: " + request.email());
        }
        user.setNombre(request.nombre());
        user.setEmail(request.email());
        return UserResponse.from(user);
    }

    @Transactional
    public void delete(Integer id) {
        userRepository.delete(findEntity(id));
    }

    @Transactional(readOnly = true)
    public User findEntity(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
    }
}

package com.giuseppe_tesse.dash_admin.dashboard_admin.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.giuseppe_tesse.dash_admin.dashboard_admin.repository.UserRepository;
import com.giuseppe_tesse.dash_admin.dashboard_admin.util.PasswordHasher;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.UserEntity;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Role;
import com.giuseppe_tesse.dash_admin.dashboard_admin.exception.*;

import java.util.List;
@Service
@Transactional
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAll() {
        return userRepository.findAll();
    }

    public Page<UserEntity> getAll(Pageable pageable){
        return userRepository.findAll(pageable);
    }

    public UserEntity getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    @Transactional
    public UserEntity save(UserEntity user) {
        log.info("Saving user: {}", user);
        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateUsernameException("Username already exists");
        }else if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }
        user.setPassword(PasswordHasher.hash(user.getPassword()));
        UserEntity saved = userRepository.save(user);
        log.info("User saved: {}", saved);
        return saved;
    }

    @Transactional
    public void delete(UserEntity user) {
        userRepository.delete(user);
    }

    @Transactional
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }

    public long count() {
        return userRepository.count();
    }

    public UserEntity getByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public UserEntity getByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public UserEntity getByRole(Role role) {
        return userRepository.findByRole(role).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    @Transactional
    public UserEntity update(Long id, UserEntity user) {
        UserEntity existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        return userRepository.save(existingUser);
    }

    public Page<UserEntity> search(String query, Pageable pageable) {
        return userRepository.search(query, pageable);
    }

    public UserEntity login(String email, String password) {
        UserEntity user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found"));
        if(!PasswordHasher.check(user.getPassword(), password)) {
            throw new InvalidPasswordException("Invalid password");
        }
        return user;
    }
}


package com.academy.englishacademy.service;

import com.academy.englishacademy.entity.User;
import com.academy.englishacademy.enums.AccountStatus;
import com.academy.englishacademy.enums.Role;
import com.academy.englishacademy.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new student
    @Transactional
    public User registerStudent(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException(
                    "This email is already registered");
        }

        user.setEmail(user.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.STUDENT);
        user.setStatus(AccountStatus.PENDING);

        return userRepository.save(user);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get all students
    public List<User> getAllStudents() {
        return userRepository.findByRole(Role.STUDENT);
    }

    // Get all teachers
    public List<User> getAllTeachers() {
        return userRepository.findByRole(Role.TEACHER);
    }

    // Get pending accounts
    public List<User> getPendingUsers() {
        return userRepository.findByStatus(AccountStatus.PENDING);
    }

    // Approve a student
    @Transactional
    public User approveStudent(Long id) {
        User user = findUserById(id);

        if (user.getRole() != Role.STUDENT) {
            throw new IllegalArgumentException(
                    "Only student accounts can be approved");
        }

        user.setStatus(AccountStatus.ACTIVE);
        return userRepository.save(user);
    }

    // Activate or deactivate an account
    @Transactional
    public User updateAccountStatus(Long id, AccountStatus status) {
        User user = findUserById(id);
        user.setStatus(status);
        return userRepository.save(user);
    }

    // Find user by ID
    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User not found with ID: " + id));
    }

    // Delete user
    @Transactional
    public void deleteUser(Long id) {
        User user = findUserById(id);
        userRepository.delete(user);
    }
}

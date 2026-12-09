
package com.academy.englishacademy.repository;

import com.academy.englishacademy.entity.User;
import com.academy.englishacademy.enums.AccountStatus;
import com.academy.englishacademy.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    List<User> findByStatus(AccountStatus status);

    List<User> findByRoleAndStatus(Role role, AccountStatus status);

    long countByRole(Role role);

    long countByStatus(AccountStatus status);
}

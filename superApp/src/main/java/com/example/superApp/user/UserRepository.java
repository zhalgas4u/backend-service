package com.example.superApp.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByLogin(String login);

    Optional<User> findByIin(String iin);

    boolean existsByLogin(String login);

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByIin(String iin);
}

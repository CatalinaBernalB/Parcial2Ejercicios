package com.icesi.bu_app.repository;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesi.bu_app.model.User;

@Repository
public interface IUserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    List<User> findByTrainerCode(Integer trainerCode);
    List<User> findByRoleType(String roleType);

    List<User> findByRoleId(Integer roleId);
}
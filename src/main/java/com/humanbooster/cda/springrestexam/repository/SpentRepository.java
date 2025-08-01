package com.humanbooster.cda.springrestexam.repository;

import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpentRepository extends JpaRepository<Spent, String> {
    Optional<Spent> findByUser(User user);
    Optional<Spent> findByAmount(Double amount);
}

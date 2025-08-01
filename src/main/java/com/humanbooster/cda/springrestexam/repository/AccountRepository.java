package com.humanbooster.cda.springrestexam.repository;

import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {
    List<Account> findByUsers_Id(String id);
}

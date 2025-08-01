package com.humanbooster.cda.springrestexam.api;

import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.repository.AccountRepository;
import com.humanbooster.cda.springrestexam.repository.SpentRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureTestDatabase
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("dev") // utilise les fixtures
class ApiAccountTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    AccountRepository accountRepository;
    @Autowired
    SpentRepository spentRepository;

    List<String> accountsId;
    List<String> spentsId;

    @BeforeEach
    void setup() {
        accountsId = accountRepository.findAll().stream().map(Account::getId).toList();
        spentsId = spentRepository.findAll().stream().map(Spent::getId).toList();
    }

    @Test
    @WithUserDetails(value = "Bernard", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldGetAccounts() throws Exception {
        mvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithUserDetails(value = "Bernard", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldGetSpents() throws Exception {
        mvc.perform(get("/api/accounts/%s/spents".formatted(accountsId.get(0))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithUserDetails(value = "Bernard", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldGetBalance() throws Exception {
        mvc.perform(get("/api/accounts/%s/balance".formatted(accountsId.get(0))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value(accountsId.get(0)));
    }

    @Test
    @WithUserDetails(value = "Bernard", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldAddSpent() throws Exception {
        mvc.perform(post("/api/accounts/%s/spents".formatted(accountsId.get(0)))
                        .header("Content-Type", "application/json")
                        .content("""
                            {
                            "label":"Test Spent",
                            "amount":99.9
                            }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.label").value("Test Spent"));
    }

    @Test
    @WithUserDetails(value = "Bernard", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldDeleteSpent() throws Exception {
        mvc.perform(delete("/api/accounts/%s/spents/%s"
                        .formatted(accountsId.get(0), spentsId.get(0))))
                .andExpect(status().isNoContent());
    }
}

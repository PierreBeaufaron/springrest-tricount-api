package com.humanbooster.cda.springrestexam.config;

import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.entity.User;
import com.humanbooster.cda.springrestexam.repository.AccountRepository;
import com.humanbooster.cda.springrestexam.repository.SpentRepository;
import com.humanbooster.cda.springrestexam.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataFixtures {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final SpentRepository spentRepository;
    private final PasswordEncoder passwordEncoder;

    public DataFixtures(
            UserRepository userRepository,
            AccountRepository accountRepository,
            SpentRepository spentRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.spentRepository = spentRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Bean
    @Profile("dev")
    public CommandLineRunner initDatabase() throws Exception {
        return args -> {
            if (userRepository.count() > 0 || accountRepository.count() > 0 || spentRepository.count() > 0) {
                return;
            }

            User user1 = new User("Bernard", passwordEncoder.encode("123456"), "ROLE_USER");
            User user2 = new User("Martine", passwordEncoder.encode("987456"), "ROLE_USER");
            User user3 = new User("Albert", passwordEncoder.encode("369852"), "ROLE_USER");
            User user4 = new User("Brigitte", passwordEncoder.encode("456789"), "ROLE_USER");

            userRepository.saveAll(List.of(user1,user2,user3, user4));

            Account account1 =  new Account("Vacances copains");
            account1.addUser(user1);
            account1.addUser(user2);
            account1.addUser(user3);
            account1.addUser(user4);
            Account account2 =  new Account("Appartement");
            account2.addUser(user1);
            account2.addUser(user2);

            accountRepository.saveAll(List.of(account1,account2));

            List<Spent> spents = new ArrayList<>(List.of(
                    new Spent("Barbecue", 212.56, account1, user1),
                    new Spent("Logement", 640.00, account1, user2),
                    new Spent("Alcool", 86.80, account1, user4),
                    new Spent("Courses", 142.50, account1, user1),
                    new Spent("Essence", 125.70, account1, user4),
                    new Spent("Bar", 84.00, account1, user2),
                    new Spent("PQ + mouchoirs", 10.80, account2, user1),
                    new Spent("Huile olive", 12.50, account2, user2),
                    new Spent("Élec février", 195.27, account2, user1),
                    new Spent("Farine", 2.30, account2, user1)
            ));

            spentRepository.saveAll(spents);

        };
    }

}

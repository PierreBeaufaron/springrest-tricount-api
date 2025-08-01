package com.humanbooster.cda.springrestexam.controller;

import com.humanbooster.cda.springrestexam.controller.dto.SpentMapper;
import com.humanbooster.cda.springrestexam.repository.SpentRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/spents")
public class SpentController {
    private final SpentRepository repository;
    private final SpentMapper spentMapper;

    public SpentController(SpentRepository repository, SpentMapper spentMapper) {
        this.repository = repository;
        this.spentMapper = spentMapper;
    }

}

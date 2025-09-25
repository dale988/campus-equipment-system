package edu.cit.fortaleza.dalechristian.campusequipmentloan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {

    @GetMapping("/")
    public String home() {
        return "Welcome to Campus Equipment Loan API!";
    }
}

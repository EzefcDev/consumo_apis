package com.babydevcode.consumo_apis.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.babydevcode.consumo_apis.services.MagicService;

@RestController
public class MagicController {

    @Autowired
    private MagicService magicService;

    @GetMapping("/rest-template/{number}")
    public Object getCardsRestTemplate(@PathVariable int number ) {
        return magicService.getCardsTemplate(number);
    }

    @GetMapping("/rest-client/{number}")
    public Object getCardsRestClient(@PathVariable int number ) {
        return magicService.getCardsClient(number);
    }


}

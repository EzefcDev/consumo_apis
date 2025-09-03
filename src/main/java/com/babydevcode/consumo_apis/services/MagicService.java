package com.babydevcode.consumo_apis.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.babydevcode.consumo_apis.dtos.CardDto;
import com.babydevcode.consumo_apis.dtos.ErrorDto;
import com.babydevcode.consumo_apis.exceptions.CardNotFoundException;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class MagicService {

    @Autowired
    private RestTemplate template;

    @Autowired
    private RestClient rest;

    public Object getCardsTemplate(int number) {
        log.info("Entrando al servicio con RESTTEMPLATE");
        Object response =  new Object();
        ErrorDto error = new ErrorDto();
        try {
            response = template.getForObject("https://api.magicthegathering.io/v1/cards/" + number, CardDto.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {            
            error.setError( e.getStatusText());
            error.setStatus(e.getStatusCode().value());
            response = error;
        } catch (RestClientException e) {
            System.out.println("Error general: " + e.getMessage());
            error.setError(e.getMessage());
        }
        log.info("Terminando el servicio con RESTTEMPLATE");
        return response;
    }

    // public Object getCardsClient(int number) {
    //     log.info("Entrando al servicio con RESTCLIENT");
    //     Object response =  new Object();
    //     ErrorDto error = new ErrorDto();
    //     try {
    //         response = rest.get()
    //                         .uri("cards/"+ number)
    //                         .retrieve()
    //                         .body(CardDto.class);
    //     } catch (HttpClientErrorException | HttpServerErrorException e) {
    //         error.setError( e.getStatusText());
    //         error.setStatus(e.getStatusCode().value());
    //         response = error;
    //     } catch (RestClientException e) {
    //         System.out.println("Error general: " + e.getMessage());
    //         error.setError(e.getMessage());
    //     }
    //     log.info("Terminando el servicio con RESTCLIEN");
    //     return response;
    // }

    public Object getCardsClient(int number) {
        log.info("Entrando al servicio con RESTCLIENT");
        Object result = rest.get()
                            .uri("cards/"+ number)
                            .retrieve()
                            .onStatus(status -> status.value() == 404, (request, response) -> {
                                log.warn("Card with number " + number + "  " + response.getStatusText());
                            })
                            .body(CardDto.class);
        
        log.info("Terminando el servicio con RESTCLIEN");
        return result;
    }

}

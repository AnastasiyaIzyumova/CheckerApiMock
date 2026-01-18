package org.example.controller;

import org.example.model.CheckRequest;
import org.example.model.CheckResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;

// localhost:8081/api/check/v1/checkDocument
// НУЖНО НАПИСАТЬ dockerfile и DockerCompose ДЛЯ ЭТОГО МОКА

@RestController
@RequestMapping("/api/check/v1")
public class CheckDocumentController {

    @PostMapping(value = "/checkDocument", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CheckResponse> check(@RequestHeader("x-token") String token, @RequestBody CheckRequest checkRequest) {

        // МОКИРУЕМ ЛОГИКУ ПРОВЕРКИ ДАННЫХ ПО ПОЛУЧЕННОМУ ДОКУМЕНТУ

        boolean valid = ThreadLocalRandom.current().nextBoolean();

        CheckResponse body = new CheckResponse();

        if (valid) {
            body.setIsValid(true);
            body.setStatus(300);
            body.setDecodeDocStatus("Документ действителен");
        } else {
            body.setIsValid(false);
            body.setStatus(301);
            body.setDecodeDocStatus("Документ недействителен");
        }

        HttpHeaders headers = new HttpHeaders();
        headers.add("content-type", "application/json; charset=utf-8");
        headers.add("date", "Mon,01 Sep 2025 11:55:38 GMT");
        headers.add("server", "Microsoft-IIS/10.0");
        headers.add("x-powered-by", "ASP.NET");

        return new ResponseEntity<>(body, headers, HttpStatus.OK);
    }
}

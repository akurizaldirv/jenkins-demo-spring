package org.von.jenkinsdemospring.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @Value("${server.port:8080}")
    private String serverPort;

    @GetMapping(value = "/ping")
    public ResponseEntity<String> ping() {
        return new ResponseEntity<String>("jenkins-demo-started on port: " + serverPort, HttpStatus.OK);
    }
}

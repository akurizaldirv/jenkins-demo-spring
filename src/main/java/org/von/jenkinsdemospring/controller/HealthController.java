package org.von.jenkinsdemospring.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping(value = "/ping")
    public ResponseEntity<String> ping() {
        return new ResponseEntity<String>("jenkins-demo prod started on port: 8081", HttpStatus.OK);
    }

    @GetMapping(value = "/ping-dev")
    public ResponseEntity<String> pingDev() {
        return new ResponseEntity<String>("jenkins-demo dev started on port: 8081", HttpStatus.OK);
    }
}

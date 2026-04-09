package org.itk.spring_jdbc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/public")
public class PublicController {

    @GetMapping
    public ResponseEntity<String> publicAction() {
        return new ResponseEntity<>("Hello from public resource", HttpStatus.OK);
    }
}

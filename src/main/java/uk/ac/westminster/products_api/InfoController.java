package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {
    @GetMapping("/info")
    public String info() {
        return "Products REST API built by Jayan Shrestha for the Object Oriented Programming module.";
    }
}

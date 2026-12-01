package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//optional to do this
@RestController
public class InfoController {

    @GetMapping("/info")
    public String info(){
        return "Products API built with Spring Boot for Week-2/Tutorial-1.";
    }
}

package org.example.springbootintroductionexercise1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    @GetMapping("/name")
    public String getName(){
        return "My name is Ammar Al-Abdullah";
    }

    @GetMapping("/age")
    public String getAge(){
        return "My age is 24";
    }

    @GetMapping("/check/status")
    public String checkStatus(){
        return "Everything OK";
    }

    @GetMapping("/health")
    public String checkHealth(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String[] getNames(){
        return new String[]{"Mohammed", "Abdullah", "Saud", "Ammar", "Yasser","Anas", "Abdulkarim"};
    }

}

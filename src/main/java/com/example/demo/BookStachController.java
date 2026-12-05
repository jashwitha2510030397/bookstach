
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookStachController {

    @GetMapping("/")
    public String home() {
        return "welcome to KLH Library";
    }

    @GetMapping("/book")
    public String book() {
        return "vocabularyEng,java,python";
    }

    @GetMapping("/user")
    public String user() {
        return "2510030397,jashwitha,cse,klh";
    }

}

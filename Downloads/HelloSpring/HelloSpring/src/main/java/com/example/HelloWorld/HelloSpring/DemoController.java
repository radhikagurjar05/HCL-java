package com.example.HelloWorld.HelloSpring;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }
    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable String name) {
        return "Hello, " + name;
    }
    @GetMapping("/")
    public String FixError() {
        return "Please use /hello or /hello/{name} to get a greeting.";
    }
}

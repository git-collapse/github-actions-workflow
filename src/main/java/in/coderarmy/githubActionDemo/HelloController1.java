package in.coderarmy.githubActionDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController1 {

    @GetMapping("/helloshubham")
    public String hello() {
        return "Hello Spring Boot!";
    }
}
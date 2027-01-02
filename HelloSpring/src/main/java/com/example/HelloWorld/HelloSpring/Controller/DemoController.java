package com.example.HelloWorld.HelloSpring.Controller;

import com.fasterxml.jackson.annotation.JsonAlias;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class DemoController {

    private final Map<String, String> users = new ConcurrentHashMap<>();

    public DemoController() {
        users.put("admin", "12345");
    }

    public record Credentials(
            @JsonAlias("name") String username,
            String password
    ) {}

    public record AuthResponse(String message) {}

    @GetMapping("/hello")
    public String SayHello() {
        return "Hello World";
    }

    @GetMapping("/hello/{name}")
    public String SayHello(@PathVariable String name) {
        return "Hello " + name;
    }

    @GetMapping("/")
    public String FixError() {
        return "Please use /hello or /hello/{name} to access the endpoints.";
    }

    @GetMapping("/login/{name}/{password}")
    public String LogIn(@PathVariable String name, @PathVariable String password)
    {
        if(password.equals(users.get(name)))
        {
            return "Welcome Congratulations, " + name+" You have successfully logged in.";
        }
        else
        {
            return "Invalid credentials.";
        }
    } // Login method ends here

    @GetMapping("/student")
    public ResponseEntity<String> studentWelcome() {

        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Student Welcome</title>
                </head>
                <body>
                    <h1 id="message"></h1>

                    <script>
                        let name = prompt("Enter your name:");

                        if (name !== null && name.trim() !== "") {
                            document.getElementById("message").textContent =
                                "Welcome Congratulations, " + name;
                        } else {
                            document.getElementById("message").textContent =
                                "Please enter a valid name.";
                        }
                    </script>
                </body>
                </html>
                """;

        return ResponseEntity.ok()
                .header("Content-Type", "text/html")
                .body(html);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody Credentials credentials) {
        if (credentials == null
                || credentials.username() == null
                || credentials.username().isBlank()
                || credentials.password() == null
                || credentials.password().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse("Username and password are required."));
        }

        if (users.putIfAbsent(credentials.username().trim(), credentials.password()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Username already exists."));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse("User registered successfully."));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody Credentials credentials) {
        if (credentials == null
                || credentials.username() == null
                || credentials.password() == null) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse("Username and password are required."));
        }

        String storedPassword = users.get(credentials.username().trim());
        if (!credentials.password().equals(storedPassword)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Invalid credentials."));
        }

        return ResponseEntity.ok(new AuthResponse("Welcome, " + credentials.username().trim() + "!"));
    }
    // New branch created and added comments in controller - Shubham Mehta
}
    //comment Add by Amol Bhardwal
}

package com.example.HelloWorld.HelloSpring.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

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

    final String name = "admin";
    final String password = "12345";

    @GetMapping("/login/{name}/{password}")
    public String LogIn(@PathVariable String name,
                        @PathVariable String password) {

        if (name.equals(this.name) && password.equals(this.password)) {
            return "Welcome Congratulations, " + name
                    + " You have successfully logged in.";
        } else {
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

    // New branch created and added comments in controller - Shubham Mehta
}
    //comment Add by Amol Bhardwal
// new branch created and added comments in controller - Kanishka Patidar
}

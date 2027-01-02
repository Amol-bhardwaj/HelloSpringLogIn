
package com.example.HelloWorld.HelloSpring.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // 1. Simple Hello API
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }

    // 2. Hello with Name
    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    // 3. Default Home Page
    @GetMapping("/")
    public String home() {
        return "Please use /hello or /hello/{name} to access the endpoint.";
    }

    // 4. Login API - HTML Login Form
    @GetMapping(value = "/login", produces = "text/html")
    public String login(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String password) {

        if (name == null || password == null) {
            return """
                    <html>
                    <body>
                        <h2>Login Page</h2>
                        <form action="/login" method="get">
                            <label>Name:</label>
                            <input type="text" name="name">
                            <br><br>

                            <label>Password:</label>
                            <input type="password" name="password">
                            <br><br>

                            <button type="submit">Log In</button>
                        </form>
                    </body>
                    </html>
                    """;
        }

        if (name.equals("Khwahish") && password.equals("1234")) {
            return "<h2>Welcome Admin!</h2>";
        } else {
            return "<h2>Invalid Credentials!</h2>";
        }
    }

    // 5. Login using PathVariable
    @GetMapping("/login/{name}/{password}")
    public String loginWithPath(
            @PathVariable String name,
            @PathVariable String password) {

        if (name.equals("Khwahish") && password.equals("1234")) {
            return "Welcome Congratulations, " + name
                    + "! You have successfully logged in.";
        } else {
            return "Invalid credentials.";
        }
    }

    // 6. Student Welcome API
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

}

## Part C Changes:
    The changes made to the main page were very simple. The title and main header of the page were changed 
    to reflect the name of the customers company "Noah's Bicycle Shop." The wording of the product and parts
    headers were also changed slightly.
    <title>Noah's Bicycle Shop</title> (Line 14)
    <h1 style="height: 50px">Noah's Bicycle Shop</h1> (Line 19)
    <h2>Part Names</h2> (Line 21)
    <h2>Product Name</h2> (Line 53)

## Part D Changes

    In part D, an about.html and AboutController.java files were created. The mainscreen.html file
    was also altered to add a link to access the about.html page.
    About.html:

    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>About Page</title>
    </head>
    <body>
    <h1> About Us</h1>
    <p>Welcome to Noah's Bike Shop! We are a small family owned bike shop located in Savannah Georgia. We are happy to answer any questions regarding how to make your next ride perfect.</p>

    <a href="http://localhost:8080/">Link
    to Main Screen</a>
    </body>
    </html>

    AboutController.java:

    package com.example.demo.controllers;

    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;

    @Controller
    public class AboutController {

        @GetMapping("/about")
        public String getAbout(Model model) {
            return "about";
        }
    }
    
    mainscreen.html changes:

    <a type="button" th:href="@{/about}">About Page</a> (Line 21)
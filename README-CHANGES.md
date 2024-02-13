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
    About.html: (full file added)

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

    AboutController.java: (full file added)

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

## Part E Changes

    Changes were made to the BootStrapData.java file. the changes made to the file 
    were to populate the mainscreen.html page with sample products and parts
    with the page is initially loaded.

    BootStrapData.java changes: (Lines 44-104)

    if (partRepository.count() == 0) {
            OutsourcedPart roadTires = new OutsourcedPart();
            roadTires.setCompanyName("Bike Tires INC.");
            roadTires.setName("Road Tires");
            roadTires.setInv(10);
            roadTires.setPrice(20.0);
            roadTires.setId(100L);
            outsourcedPartRepository.save(roadTires);

            OutsourcedPart offRoadTires = new OutsourcedPart();
            offRoadTires.setCompanyName("Bike Tires INC.");
            offRoadTires.setName("Off Road Tires");
            offRoadTires.setInv(15);
            offRoadTires.setPrice(25.0);
            offRoadTires.setId(101L);
            outsourcedPartRepository.save(offRoadTires);

            OutsourcedPart spokes = new OutsourcedPart();
            spokes.setCompanyName("Bike Parts Limited");
            spokes.setName("Bike Spokes");
            spokes.setInv(5);
            spokes.setPrice(30.0);
            spokes.setId(102L);
            outsourcedPartRepository.save(spokes);

            OutsourcedPart chain = new OutsourcedPart();
            chain.setCompanyName("Bike Parts Limited");
            chain.setName("Bike Chain");
            chain.setInv(30);
            chain.setPrice(25.0);
            chain.setId(103L);
            outsourcedPartRepository.save(chain);

            OutsourcedPart handleBars = new OutsourcedPart();
            handleBars.setCompanyName("Bike Parts Limited");
            handleBars.setName("Bike Handlebars");
            handleBars.setInv(10);
            handleBars.setPrice(30.0);
            handleBars.setId(104L);
            outsourcedPartRepository.save(handleBars);
        }

        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }


        if (productRepository.count() == 0) {
            Product bicycle = new Product("bicycle", 100.0, 15);
            Product unicycle = new Product("unicycle", 100.0, 15);
            Product tricycle = new Product("tricycle", 125.0, 15);
            Product mountainBike = new Product("mountain bike", 100.0, 15);
            Product roadBike = new Product("road bike", 95.0, 15);

            productRepository.save(bicycle);
            productRepository.save(unicycle);
            productRepository.save(tricycle);
            productRepository.save(mountainBike);
            productRepository.save(roadBike);
        }
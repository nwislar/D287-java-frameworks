## Part C Changes:
    The changes made to the main page were very simple. The title and main header of the page were changed 
    to reflect the name of the customers company "Noah's Bicycle Shop." The wording of the product and parts
    headers were also changed slightly.
    <title>Noah's Bicycle Shop</title> (line 14)
    <h1 style="height: 50px">Noah's Bicycle Shop</h1> (line 19)
    <h2>Part Names</h2> (line 21)
    <h2>Product Name</h2> (line 53)

## Part D Changes:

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

## Part E Changes:

    Changes were made to the BootStrapData.java file. the changes made to the file 
    were to populate the mainscreen.html page with sample products and parts
    with the page is initially loaded.

    BootStrapData.java changes: (lines 44-104)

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

## Part F Changes:

    In part F, a "Buy Now" button was added to the mainscreen.html file in 
    order to create a post request to determine whether or not a product was
    eligible top be purchased based on the quantity of the products inventory.
    A controller for the button was created (BuyNowController.java) to handle 
    the post request. If the product was in stock, the user was directed to the 
    success.html page to show they purchased the part. The quantity of the 
    product is decreased if the purchase was successful. This change was made by 
    creating decInv() in Product.java If the product was out of stock, the user 
    was redirected to the failure.html file to show the purchase was not completed. 

    mainscreen.html changes:

    <form th:action="@{/buyProduct(productID=${tempProduct.id})}" method="POST">
        <input type="submit" value="Buy Now" class="btn btn-primary btn-sm mb-3">
    </form>

    Product.java changes: (line 82)

    public void decInv() {this.inv = inv - 1; }

    BuyNowController.java changes: (full file added):

    package com.example.demo.controllers;

    import com.example.demo.domain.Product;
    import com.example.demo.repositories.ProductRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestParam;

    import java.util.Optional;
    
    @Controller
    public class BuyNowController {

        @Autowired
        private ProductRepository productRepository;
    
        @PostMapping("/buyProduct")
        public String buyProduct(@RequestParam("productID") long theID, Product product) {
            Optional<Product> productInv = productRepository.findById(theID);
            if (productInv.isPresent()) {
                Product productCount = productInv.get();
                if (productCount.getInv() > 0) {
                    productCount.decInv();
                    productRepository.save(productCount);
                    return "redirect:/success";
                }
            }
            return "redirect:/failure";
        }
    }

    success.html changes (full file added):

    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Success</title>
    </head>
    <body>
    <h1>Success! You have purchased a product!</h1>
    <a href="http://localhost:8080/">Link
        to Main Screen</a>
    </body>
    </html>

    SuccessController.java changes (full file added):

    package com.example.demo.controllers;

    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    
    @Controller
    public class SuccessController {
    
        @GetMapping("/success")
            public String getProductSuccess(Model model) {
            return "success";
        }
    }

    failure.html changes (full file added):

    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Failure</title>
    </head>
    <body>
    <h1>You were unable to purchase product!</h1>
    <a href="http://localhost:8080/">Link
        to Main Screen</a>
    </body>
    </html>

    FailureController.java changes (full file added):

    package com.example.demo.controllers;

    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    
    @Controller
    public class FailureController {
    
        @GetMapping("/failure")
        public String purchaseFailure(Model model) {
            return "failure";
        }
    }

## Part G Changes


    The maxInv and minInv fields were added to the parts.java 
    file as well as to the inhouse and outsourced parts forms. 
    application.properties was renamed and checks to make sure 
    maxInv and minInv were withing the correct bounds.

    application.properties changes: (line 6)

    spring.datasource.url=jdbc:h2:file:~/D287-application

    Part.java changes: (lines 33-36, 52-59, 93-105)

     @Min(value = 0, message = "Inventory value must be positive")
    int minInv;
    @Max(value = 50, message = "Inventory quantity must not exceed 50 items")
    int maxInv;

     public Part(long id, String name, double price, int inv, int minInv, int maxInv) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inv = inv;
        this.minInv = minInv;
        this.maxInv = maxInv;
    }

     public int getMinInv() {
        return minInv;
    }

    public void setMinInv(int minInv) {
        this.minInv = minInv;
    }

    public int getMaxInv() {
        return maxInv;
    }

    public void setMaxInv(int maxInv) {
        this.maxInv = maxInv;
    }

    OutsourcedPartForm.html changes: (lines 25-29)

     <p><input type="text" th:field="*{minInv}" placeholder="Minimum Inventory" class="form-control mb-4 col-4"/></p>
    <p style="color: red" th:if="${#fields.hasErrors('minInv')}" th:errors="*{minInv}"></p>

    <p><input type="text" th:field="*{maxInv}" placeholder="Maximum Inventory" class="form-control mb-4 col-4"/></p>
    <p style="color: red" th:if="${#fields.hasErrors('maxInv')}" th:errors="*{maxInv}"></p>

    InhousePartForm.html changes: (lines 26-30)

     <p><input type="text" th:field="*{minInv}" placeholder="Minimum Inventory" class="form-control mb-4 col-4"/></p>
    <p style="color: red" th:if="${#fields.hasErrors('minInv')}" th:errors="*{minInv}"></p>

    <p><input type="text" th:field="*{maxInv}" placeholder="Maximum Inventory" class="form-control mb-4 col-4"/></p>
    <p style="color: red" th:if="${#fields.hasErrors('maxInv')}" th:errors="*{maxInv}"></p>

    

## Part H Changes:


    Validations were added to check to see if the maximum and minimum requirements
    are met. Validations to make sure a parts inventory would not go below the
    minimum inventory if added to a product in the product form as well.

    AddInhousePartController.java Changes: (lines 42-46)

     if (part.getInv() < part.getMinInv()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory cannot be below the minimum");
        } else if (part.getInv() > part.getMaxInv()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory cannot be above the maximum");
        }
    
    AddOutsourcedPartController.java Changes: (lines 43-47)

     if (part.getInv() < part.getMinInv()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory cannot be below the minimum");
        } else if (part.getInv() > part.getMaxInv()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory cannot be above the maximum");
        }

     EnufPartsValidator.java Changes: (line 36)

    if (p.getInv()<(product.getInv()-myProduct.getInv()) || p.getInv() -1 < p.getMinInv())return false;

    ValidEnufParts.java Changes: (line 20)

    String message() default  "There aren't enough parts in inventory to add this part to the product.";

    productForm.html Changes: (line 26)

    <ul><li style="color: red" th:each="err: ${#fields.allErrors()}" th:text="${err}"></li></ul>

## Part I changes:

    for part I, two unit test were created to test the min and max inventory form fields for the parts form.

    PartTest.java changes: (lines 104-120)

       @Test
    void setMinInv() {
        int minInv = 10;
        partIn.setInv(minInv);
        assertEquals(minInv, partIn.getInv());
        partOut.setInv(minInv);
        assertEquals(minInv, partOut.getInv());
    }

    @Test
    void setMaxInv() {
        int maxInv = 50;
        partIn.setInv(maxInv);
        assertEquals(maxInv, partIn.getInv());
        partOut.setInv(maxInv);
        assertEquals(maxInv, partOut.getInv());
    }
    
## Part J Changes:

    The DeletePartValidator.java was removed from the project because it was not used.

       deleted:    src/main/java/com/example/demo/validators/DeletePartValidator.java

    
package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {


        if (partRepository.count() == 0) {
            OutsourcedPart roadTires = new OutsourcedPart();
            roadTires.setCompanyName("Bike Tires INC.");
            roadTires.setName("Road Tires");
            roadTires.setInv(10);
            roadTires.setPrice(20.0);
            roadTires.setId(100L);
            roadTires.setMinInv(0);
            roadTires.setMaxInv(50);
            outsourcedPartRepository.save(roadTires);

            OutsourcedPart offRoadTires = new OutsourcedPart();
            offRoadTires.setCompanyName("Bike Tires INC.");
            offRoadTires.setName("Off Road Tires");
            offRoadTires.setInv(15);
            offRoadTires.setPrice(25.0);
            offRoadTires.setId(101L);
            offRoadTires.setMinInv(0);
            offRoadTires.setMaxInv(50);
            outsourcedPartRepository.save(offRoadTires);

            OutsourcedPart spokes = new OutsourcedPart();
            spokes.setCompanyName("Bike Parts Limited");
            spokes.setName("Bike Spokes");
            spokes.setInv(5);
            spokes.setPrice(30.0);
            spokes.setId(102L);
            spokes.setMinInv(0);
            spokes.setMaxInv(50);
            outsourcedPartRepository.save(spokes);

            OutsourcedPart chain = new OutsourcedPart();
            chain.setCompanyName("Bike Parts Limited");
            chain.setName("Bike Chain");
            chain.setInv(30);
            chain.setPrice(25.0);
            chain.setId(103L);
            chain.setMinInv(0);
            chain.setMaxInv(50);
            outsourcedPartRepository.save(chain);

            OutsourcedPart handleBars = new OutsourcedPart();
            handleBars.setCompanyName("Bike Parts Limited");
            handleBars.setName("Bike Handlebars");
            handleBars.setInv(10);
            handleBars.setPrice(30.0);
            handleBars.setId(104L);
            handleBars.setMinInv(0);
            handleBars.setMaxInv(50);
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

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}

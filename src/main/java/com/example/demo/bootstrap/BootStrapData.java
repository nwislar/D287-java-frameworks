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
            OutsourcedPart headLight = new OutsourcedPart();
            headLight.setCompanyName("4 In 1 Parts");
            headLight.setName("Headlight");
            headLight.setInv(10);
            headLight.setPrice(100.0);
            headLight.setId(100L);
            headLight.setMinInv(0);
            headLight.setMaxInv(50);
            outsourcedPartRepository.save(headLight);

            OutsourcedPart carburetor = new OutsourcedPart();
            carburetor.setCompanyName("4 In 1 Parts");
            carburetor.setName("Carburetor");
            carburetor.setInv(15);
            carburetor.setPrice(200.0);
            carburetor.setId(101L);
            carburetor.setMinInv(0);
            carburetor.setMaxInv(50);
            outsourcedPartRepository.save(carburetor);

            OutsourcedPart exhaustPipe = new OutsourcedPart();
            exhaustPipe.setCompanyName("4 In 1 Parts");
            exhaustPipe.setName("Exhaust Pipe");
            exhaustPipe.setInv(5);
            exhaustPipe.setPrice(100.0);
            exhaustPipe.setId(102L);
            exhaustPipe.setMinInv(0);
            exhaustPipe.setMaxInv(50);
            outsourcedPartRepository.save(exhaustPipe);

            OutsourcedPart motorcycleTires = new OutsourcedPart();
            motorcycleTires.setCompanyName("4 In 1 Parts");
            motorcycleTires.setName("Motorcycle Tires");
            motorcycleTires.setInv(30);
            motorcycleTires.setPrice(125.0);
            motorcycleTires.setId(103L);
            motorcycleTires.setMinInv(0);
            motorcycleTires.setMaxInv(50);
            outsourcedPartRepository.save(motorcycleTires);

            OutsourcedPart handleBars = new OutsourcedPart();
            handleBars.setCompanyName("4 In 1 Parts");
            handleBars.setName("Motorcycle Handlebars");
            handleBars.setInv(10);
            handleBars.setPrice(75.0);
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
            Product motoHelmet = new Product("Motorcycle Helmet", 100.0, 15);
            Product cB750 = new Product("Honda CB 750", 4000.0, 15);
            Product triumph = new Product("Honda Triumph", 9500.0, 15);
            Product jacket = new Product("Motorcycle Jacket", 100.0, 15);
            Product scout = new Product("Indian Scout", 15000.0, 15);

            productRepository.save(motoHelmet);
            productRepository.save(cB750);
            productRepository.save(triumph);
            productRepository.save(jacket);
            productRepository.save(scout);
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}

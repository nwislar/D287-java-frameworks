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

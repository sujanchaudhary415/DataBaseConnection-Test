package com.sujan.simplewebapp.controller;

import com.sujan.simplewebapp.model.Product;
import com.sujan.simplewebapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;


    @GetMapping("/products")
    public List<Product> getProducts()
    {
        return service.getProducts();
    }

    @GetMapping("/products/{prodId}")
    public Product getProductById(@PathVariable int prodId)
    {
        return service.getProductById(prodId);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product prod)
    {
        service.addProduct(prod);
        return prod;
    };

    @PutMapping("/products")
    public Product updateProduct(@RequestBody Product prod)
    {
        service.updateProduct(prod);
        return prod;
    }

    @DeleteMapping("/products/{prodId}")
    public void deleteProduct(@PathVariable int prodId)
    {
        service.deleteProduct(prodId);
    }


}

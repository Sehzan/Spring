package com.hitech.WebApp.Controllers;


import com.hitech.WebApp.Models.Product;
import com.hitech.WebApp.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductManager
{
    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public List<Product> getProducts()
    {
        return productService.getProducts();
    }
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id)
    {
        return productService.productById(id);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product)
    {
        System.out.println("Adding product " + product);
        productService.addProduct(product);
    }
}

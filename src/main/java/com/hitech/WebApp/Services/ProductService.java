package com.hitech.WebApp.Services;

import com.hitech.WebApp.Models.Product;
import com.hitech.WebApp.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class ProductService
{
//    List<Product> products = new ArrayList<>( Arrays.asList(
//            new Product(101, "S26 Ultra", 150000),
//            new Product(102, "Iphone", 130000)));
    @Autowired
    ProductRepo repo;

    public List<Product> getProducts()
    {
        //return products;
        return repo.findAll();
    }

    public Product productById(int id)
    {
        /*return products.stream()
                .filter(p -> p.getProductId() == id)
                .findFirst()
                .orElse(new Product(100, "No item", 0));
                //.get();*/
        return repo.findById(id).orElse(new Product());
    }

    public void addProduct(Product product)
    {
        //products.add(product);
        repo.save(product);
    }
    public void updateProduct(Product product)
    {
        repo.save(product);
    }
    public void deleteProduct(int id)
    {
        repo.deleteById(id);
    }
}

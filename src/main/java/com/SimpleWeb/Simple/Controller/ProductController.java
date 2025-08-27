package com.SimpleWeb.Simple.Controller;

import com.SimpleWeb.Simple.Model.Product;
import com.SimpleWeb.Simple.Service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController
{
    @Autowired
    private ProductService productservice ;

    @GetMapping("/products")
    public List<Product> getProduct2()
    {
        return productservice.getProduct();
    }
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id)
    {
        return productservice.getProductByID(id) ;
    }
    @PostMapping("/products")
    public void addProduct(@RequestBody Product product)
    {
        System.out.println(product);
        productservice.addProduct(product) ;
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product)
    {
        productservice.updateProduct(product);
    }
    @DeleteMapping("/products")
    public void deleteProduct(@RequestBody Product product)
    {
        productservice.deleteProduct(product) ;
    }
    @DeleteMapping("/deleteproduct/{id}")
    public void deleteRecordByID(@PathVariable int id)
    {
        productservice.deleteProductByID(id) ;
    }

}

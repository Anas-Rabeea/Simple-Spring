package com.SimpleWeb.Simple.Service;

import com.SimpleWeb.Simple.Model.Product;

import com.SimpleWeb.Simple.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class ProductService
{
    @Autowired
    private ProductRepo  productRepo;
    public List<Product> getProduct()
    {
        return productRepo.findAll();
    }
    public Product getProductByID(int id)
    {
         return productRepo.findById(id).orElse(null);
    }
    public void addProduct( Product product)
    {
        productRepo.save(product) ;
    }
    public void updateProduct(Product product)
    {
        // if the object is existed it will update its values
        productRepo.save(product) ;
    } // end update method

    // Delete Method
    public void deleteProduct(Product product)
    {
        productRepo.delete(product) ;
    }
    public void deleteProductByID(int id)
    {
        productRepo.deleteById(id);
    }
} // end class

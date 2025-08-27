package com.SimpleWeb.Simple.Repository;

import com.SimpleWeb.Simple.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>
{


}

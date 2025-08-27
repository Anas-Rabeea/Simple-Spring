package com.SimpleWeb.Simple.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Component
@Entity
public class Product
{
    @Id
    private int id ;
    private String name ;
    private int price ;
    private boolean valid ;

    public void setId(int id)
    {
        this.id = id ;
    }
    public int getId()
    {
        return id ;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public int getPrice()
    {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public boolean isValid() {
        return valid;
    }
    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public Product(int id , String name , int price , boolean valid)
   {
       this.id = id ;
       this.name  = name ;
       this.price = price ;
       this.valid = valid ;
   }

   public Product() {}
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", valid=" + valid +
                '}';
    }
}

package com.Padmaja.SimpleWebApp.service;
import com.Padmaja.SimpleWebApp.model.Product;
import com.Padmaja.SimpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101,"Iphone",50000),
//                                           new Product(102,"Canon Camera" , 70000),
//                                           new Product(103,"Shure Mic",10000)));
    public List<Product> getProducts(){
//        return products;
        return repo.findAll();

    }
    public Product getProductById(int prodId){
        return repo.findById(prodId).orElse(new Product());
        //        return products.stream().filter(p -> p.getProdId() == prodId).findFirst().orElse(new Product(100,"NO ITEM",0));
    }

    public void addProduct(Product prod){
        repo.save(prod);
//        products.add(prod);
    }

    public void updateProduct(Product prod){
//        int index = 0;
//        for(int i = 0;i<products.size();i++){
//            if(products.get(i).getProdId() == prod.getProdId())
//                index = i ;
//            products.set(index , prod);
//        }
        repo.save(prod);
    }
    public void deleteProduct(int prodId){
//        int index = 0;
//        for(int i = 0;i<products.size();i++){
//            if(products.get(i).getProdId() == prodId)
//                index = i ;
//            products.remove(index);
//        }
        repo.deleteById(prodId);
    }
}


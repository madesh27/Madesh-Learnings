package com.madesh.simpleWebApp.service;

import com.madesh.simpleWebApp.model.Products;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductServices {
    List<Products> productsList = new ArrayList<>( Arrays.asList(
            new Products(101, "Hair dryer", 10000),
            new Products(102, "Shampoo", 5000),
            new Products(103, "Conditioner", 7000)));

    public List<Products> getProdlist() {
        System.out.println("Products list is called..... <> " + productsList);
        return productsList;
    }

    public Products getprodbyID(int prodID) {
        return productsList.stream().filter(s -> s.getProductID() == prodID).findFirst().orElse(new Products(prodID, "No item", 0));
    }

    public void addProduct(Products prods) {
        productsList.add(prods);
    }

    public void updateProdlist (Products prods) {
        int index =0;
        for(int i = 0 ; i<productsList.size(); i++) {
            if(productsList.get(i).getProductID() == prods.getProductID()) {
                index = i;
                productsList.set(index, prods);
            }
        }
    }
}



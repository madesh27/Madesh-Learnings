package com.madesh.simpleWebApp.controller;

import com.madesh.simpleWebApp.model.Products;
import com.madesh.simpleWebApp.service.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductsController {
    @Autowired
    ProductServices productServices;

    @GetMapping("/Products")
    public List<Products> getProducts() {
        System.out.println("List of Products goin to return  <> " + productServices.getProdlist());
        return productServices.getProdlist();
    }

    @GetMapping("/ProductsbyID/{prodID}")
    public Products getproductsByID (@PathVariable int prodID) {
        return productServices.getprodbyID (prodID);
    }

    @PostMapping("/AddProducts")
    public void addproductList (@RequestBody Products prods) {
        System.out.println("getting products are <> " + prods);
        productServices.addProduct(prods);
    }

    @PutMapping("/updateProdlist")
    public void updateProdlist(@RequestBody Products prods) {
        System.out.println("Inside the Update " + prods);
        productServices.updateProdlist(prods);
    }
}

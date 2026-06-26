package com.madesh.simpleWebApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Products {
    private int ProductID;
    private String ProductName;
    private int ProductPrice;
}

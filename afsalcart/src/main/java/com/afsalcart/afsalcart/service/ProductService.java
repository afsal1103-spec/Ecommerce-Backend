package com.afsalcart.afsalcart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.afsalcart.afsalcart.entity.Product;
import com.afsalcart.afsalcart.repository.ProductRepository;

@Service
public class ProductService {

  @Autowired
  private ProductRepository productrepo;
  
  
  public List<Product> getAllProducts(){
	  List<Product> products = productrepo.findAll();
	  return products;
  }
}

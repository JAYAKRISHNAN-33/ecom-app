package com.ecom.ecom_application.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecom.ecom_application.dto.ProductReq;
import com.ecom.ecom_application.dto.ProductRes;
import com.ecom.ecom_application.entity.Product;
import com.ecom.ecom_application.repo.ProductRepo;
import lombok.NoArgsConstructor;


@Service
@NoArgsConstructor
public class ProductService {
    @Autowired
    ProductRepo productRepo;
    public List<ProductRes>getAll(){
        return productRepo.findByActiveTrue().stream().
        map(this::mapToResponse).toList();
    }
    public Optional<ProductRes> getProductById(Long id) {
        return productRepo.findById(id).map(this::mapToResponse);
    }
    public ProductRes addProduct(ProductReq req){
        Product p = new Product();
        updateFromRequest(p,req);
        Product pp = productRepo.save(p);
        return mapToResponse(pp);
    }
    public boolean updateProduct(Long id,ProductReq req){
        Optional<Product> product = productRepo.findById(id);
        if(product.isEmpty()){
            return false;
        }
        Product p = product.get();
        updateFromRequest(p,req);
        productRepo.save(p);
        return true;
    }
    public boolean deleteProduct(Long id){
        return productRepo.findById(id).
        map(product->{
            product.setActive(false);
            productRepo.save(product);
            return true;
        }).orElse(false);
        }
        public List<ProductRes> searchProduct(String keyword) {
           return productRepo.searchProduct(keyword).stream().
           map(this::mapToResponse).
           collect(Collectors.toList());
        }
    private ProductRes mapToResponse(Product pp) {
        ProductRes res = new ProductRes();
        res.setId(pp.getId());
        res.setName(pp.getName());
        res.setCategory(pp.getCategory());
        res.setDescription(pp.getDescription());
        res.setPrice(pp.getPrice());
        res.setQuantity(pp.getQuantity());
        return res;
    }
    private void updateFromRequest(Product p, ProductReq req) {
        p.setName(req.getName());
        p.setCategory(req.getCategory());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setQuantity(req.getQuantity());
        p.setImageUrl(req.getImageUrl());
    }
}

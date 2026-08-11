package com.ecom.ecom_application.controler;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ecom.ecom_application.dto.ProductReq;
import com.ecom.ecom_application.dto.ProductRes;
import com.ecom.ecom_application.repo.ProductRepo;
import com.ecom.ecom_application.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
@RequestMapping("/product/api")
public class ProductControler {
    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductRes>> getAllProducts(){
        return new ResponseEntity<>(productService.getAll(), HttpStatus.OK);
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<Optional<ProductRes>> getProduct(@PathVariable Long id){
        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<String> addProduct(@RequestBody ProductReq productReq) {
        productService.addProduct(productReq);
        return new ResponseEntity<>("added successfully",HttpStatus.CREATED);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody ProductReq productReq) {
        boolean status = productService.updateProduct(id,productReq);
        if(status)
        return ResponseEntity.ok("updated Successully");
        return ResponseEntity.notFound().build();
    } 
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        boolean status = productService.deleteProduct(id);
        if(status)
            return ResponseEntity.ok("Deleted successfully");
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductRes>> searchProduct(@RequestParam String keyword) {
        return new ResponseEntity<>(productService.searchProduct(keyword),HttpStatus.OK);
    }
    
}

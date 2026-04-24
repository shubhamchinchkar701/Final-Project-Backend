package com.example.projectBackend.Controller;

import com.example.projectBackend.DTO.ProductDTO;
import com.example.projectBackend.Entity.Product;
import com.example.projectBackend.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    @Autowired
    private final ProductService service;

    public ProductController(ProductService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ProductDTO dto){
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        System.out.println(dto);
        return service.update(id,dto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        return   service.delete(id);
    }

    @GetMapping
    public ResponseEntity<List<Product>> all(){
        return service.getAllProduct();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping("/farmer/{id}")
    public ResponseEntity<?>getByFarmerId(@PathVariable long id){
        return service.getByFarmerId(id);
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<?>getByCat_id(@PathVariable Long id){
        return service.getByCat_Id(id);
    }

}

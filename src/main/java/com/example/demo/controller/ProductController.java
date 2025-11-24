package com.example.demo.controller;

import com.example.demo.dto.ProductDTO;
import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ------------------------------
    // CREAR PRODUCTO
    // ------------------------------
    @PostMapping
    public ResponseEntity<?> createProduct(
            @RequestParam String name,
            @RequestParam String price,
            @RequestParam String category,
            @RequestParam String size,
            @RequestParam MultipartFile image) {

        try {
            productService.saveProduct(name, price, category, size, image);
            return ResponseEntity.ok("Producto creado");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error guardando el producto");
        }
    }

    // ------------------------------
    // LISTAR PRODUCTOS
    // ------------------------------
    @GetMapping
    public List<ProductDTO> getProducts() {
        return productService.getProducts();
    }

    // ------------------------------
    // OBTENER PRODUCTO POR ID
    // ------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        try {
            Product product = productService.getProductById(id);
            ProductDTO dto = ProductDTO.fromEntity(product);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }
    }

    // ------------------------------
    // EDITAR / ACTUALIZAR PRODUCTO
    // ------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String price,
            @RequestParam String category,
            @RequestParam String size,
            @RequestParam(required = false) MultipartFile image) {

        try {
            productService.updateProduct(id, name, price, category, size, image);
            return ResponseEntity.ok("Producto actualizado");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error actualizando producto");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }
    }

    // ------------------------------
    // ELIMINAR PRODUCTO
    // ------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok("Producto eliminado");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }
    }

    // ------------------------------
    // FILTRAR POR CATEGORÍA
    // ------------------------------
    @GetMapping("/category/{category}")
    public List<ProductDTO> getByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }
}

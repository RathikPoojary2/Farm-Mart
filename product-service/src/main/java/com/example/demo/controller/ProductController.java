package com.example.demo.controller; 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController; 
import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired 
	private ProductService service;
	@PostMapping("/add") 
	public Product addProduct(@Valid @RequestBody Product product) {
		return service.addProduct(product);
		}
	@GetMapping public List<Product> getAllProducts(){ 
		return service.getAllProducts(); 
		}
	@DeleteMapping("/{id}")
	public String deleteProducts(@PathVariable Long id) {
		service.deleteProduct(id); 
		return "Deleted"; 
		}
	@GetMapping("/{id}") 
	public Product getProduct(@PathVariable Long id) {
		return service.getProduct(id); 
		}
	@PutMapping("/reduce/{id}")
	public Product reduceStock(@PathVariable Long id, @RequestParam int quantity) {
	    return service.reduceStock(id, quantity);
	}
	}
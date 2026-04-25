package com.example.demo.service;
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.demo.entity.Product; 
import com.example.demo.repository.ProductRepository;
@Service public class ProductService {
	@Autowired private ProductRepository repo;
	public Product addProduct(Product product) {
		return repo.save(product);
		}
	public List<Product> getAllProducts(){
		return repo.findAll();
		}
	public void deleteProduct(Long id) { 
		repo.deleteById(id);
		} 
	public Product getProduct(long id) {
		return repo.findById(id).orElseThrow(()-> new RuntimeException("Product Not found")); 
		}
	public Product reduceStock(Long id, int quantity) {

	    Product product = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Product not found"));

	    if (product.getQuantity() < quantity) {
	        throw new RuntimeException("Insufficient stock");
	    }

	    product.setQuantity(product.getQuantity() - quantity);

	    return repo.save(product);
	}
	}
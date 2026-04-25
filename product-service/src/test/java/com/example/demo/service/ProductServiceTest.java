package com.example.demo.service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*; 
import java.util.*;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository; 
import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test;
import org.mockito.*;
class ProductServiceTest {
	@Mock 
	private ProductRepository repo;
	
	@InjectMocks 
	private ProductService service;
	
	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
		}
	@Test void testAddProduct() {
		Product p = new Product(); 
		p.setId(1L); when(repo.save(p)).thenReturn(p);
		Product result = service.addProduct(p);
		assertEquals(1L, result.getId());
		}
	@Test void testGetAllProducts() {
		when(repo.findAll()).thenReturn(Arrays.asList(new Product(), new Product()));
		List<Product> list = service.getAllProducts();
		assertEquals(2, list.size()); 
		}
	@Test void testDeleteProduct() {
		service.deleteProduct(1L);
		verify(repo).deleteById(1L);
		}
	@Test void testGetProductSuccess() { 
		Product p = new Product();
		p.setId(1L); when(repo.findById(1L)).thenReturn(Optional.of(p));
		Product result = service.getProduct(1L);
		assertEquals(1L, result.getId());
		}
	@Test void testGetProductNotFound() {
		when(repo.findById(1L)).thenReturn(Optional.empty());
		RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getProduct(1L));
		assertEquals("Product Not found", ex.getMessage());
		}
	
	}
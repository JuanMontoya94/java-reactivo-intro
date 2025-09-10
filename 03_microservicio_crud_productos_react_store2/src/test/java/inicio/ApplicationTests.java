package inicio;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import Service.ProductService;
import model.Product;
import reactor.test.StepVerifier;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringBootTest
class ApplicationTests {

	@Autowired
	ProductService productService;
	
	@Test
	@Order(1)
	void testCatalog() {
		
		StepVerifier.create(productService.catalog())
		.expectNextCount(8)
		.verifyComplete();
		
		
		
	}
	
	@Test
	@Order(2)
	void testProductsCategory() {
		
		StepVerifier.create(productService.productCategory("Alimentación"))
		.expectNextMatches(t -> t.getName().equals("Azucar"))
		.expectNextMatches(t -> t.getName().equals("Leche"))
		.expectNextMatches(t -> t.getName().equals("Huevos"))
		.verifyComplete();
		
	}
	
	@Test
	@Order(3)
	void testEraseProduct() {
		StepVerifier.create(productService.eraseProduct(103))
		.expectNextMatches(t -> t.getName().equals("Mesa"))
		.verifyComplete();
		
	}
	
	@Test
	@Order(4)
	void testUpProduct() {
		Product p = new Product(150, "Jabon", "Limpieza", 8.7, 12);
		
		StepVerifier.create(productService.upProduct(p))
		.expectComplete()
		.verify();
		
	}
	
	

}

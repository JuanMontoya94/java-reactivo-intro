package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Service.ProductService;
import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin("*")
@RestController
public class ProductsController {
	
	@Autowired
	ProductService productService;
	
	@GetMapping(value="products")
	public ResponseEntity<Flux<Product>> products(){
		return new ResponseEntity<>(productService.catalog(),HttpStatus.OK);
	}
	
	@GetMapping(value="productsCategory/{category}")
	public ResponseEntity<Flux<Product>> productCategory(@PathVariable("category") String category){
		return new ResponseEntity<>(productService.productCategory(category),HttpStatus.OK);
	}
	
	@GetMapping(value="products/{code}")
	public ResponseEntity<Mono<Product>> productCode(@PathVariable("code") int code){
		return new ResponseEntity<>(productService.codProduct(code),HttpStatus.OK);
	}
	
	@PostMapping(value="up", consumes= MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Mono<Void>> upProduct(@RequestBody() Product product) {
		product.setNeww(true);
		return new ResponseEntity<>(productService.upProduct(product),HttpStatus.OK);
	}
	
	@DeleteMapping(value="erase")
	public Mono<ResponseEntity<Product>> eraseProduct(@RequestParam("code") int code) {
		return productService.eraseProduct(code)
				.map(t -> new ResponseEntity<>(t,HttpStatus.OK))
				.switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
	}
	
	@PutMapping(value="update")
	public Mono<ResponseEntity<Product>> updateProduct(@RequestParam("code") int code, @RequestParam("price") double price) {
		return productService.updateProduct(code, price)
				.map(t -> new ResponseEntity<>(t,HttpStatus.OK))
				.switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
	}
}

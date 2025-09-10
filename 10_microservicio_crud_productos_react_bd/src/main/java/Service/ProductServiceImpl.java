package Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import repository.ProductsRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductsRepository productsRepository;
	
	
	@Override
	public Flux<Product> catalog() {
		
		return productsRepository.findAll();
	}

	@Override
	public Flux<Product> productCategory(String category) {
		
		return productsRepository.findByCategory(category);
		
	}

	@Override
	public Mono<Product> codProduct(int code) {
		return productsRepository.findById(code);
	}

	@Override
	public Mono<Void> upProduct(Product product) {
		return codProduct(product.getCodProduct())//Mono<Product>
				.switchIfEmpty(Mono.just(product)
						.flatMap(t -> productsRepository.save(t)))//Mono<Product>
						.then();//Mono<Void>

	}

	@Override
	public Mono<Product> eraseProduct(int code) {

		return codProduct(code)//Mono<Product>
				.flatMap(t -> productsRepository.deleteById(code)
				.then(Mono.just(t))
				);
	}

	@Override
	public Mono<Product> updateProduct(int code, double precio) {
		return codProduct(code)//Mono<Product>
				.flatMap(t -> {
					t.setPrice(precio);
					
					return productsRepository.save(t);
				});
	}

}

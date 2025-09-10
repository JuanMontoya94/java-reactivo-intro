package Service;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
	Flux<Product> catalog();
	Flux<Product> productCategory(String category);
	Mono<Product> codProduct(int code);
	Mono<Void> upProduct(Product product);
	Mono<Product> eraseProduct(int code);
	Mono<Product> updateProduct(int code, double precio);
}

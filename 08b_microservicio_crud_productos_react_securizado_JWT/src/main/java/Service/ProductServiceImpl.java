package Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductServiceImpl implements ProductService {

	private static List<Product> products = new ArrayList<>(List.of(
		    new Product(100, "Azucar", "Alimentación", 1.10, 20),
		    new Product(101, "Leche", "Alimentación", 1.20, 15),
		    new Product(102, "Jabón", "Limpieza", 0.89, 30),
		    new Product(103, "Mesa", "Hogar", 125, 4),
		    new Product(104, "Televisión", "Hogar", 650, 10),
		    new Product(105, "Huevos", "Alimentación", 2.20, 30),
		    new Product(106, "Fregona", "Limpieza", 3.40, 6),
		    new Product(107, "Detergente", "Limpieza", 8.7, 12)
		));
	
	@Override
	public Flux<Product> catalog() {
		
		return Flux.fromIterable(products);
	}

	@Override
	public Flux<Product> productCategory(String category) {
		
		return catalog()//Flux<Product>
				.filter(x -> x.getCategory().equals(category));
		
	}

	@Override
	public Mono<Product> codProduct(int code) {
		return catalog()//Flux<Product>
				.filter(t -> t.getCodProduct()==code)//Flux<Product>
				.next();//Mono<Product>
	}

	@Override
	public Mono<Void> upProduct(Product product) {
		return codProduct(product.getCodProduct())//Mono<Product>
				.switchIfEmpty(Mono.just(product)
						.map(t -> {
							products.add(product);
							return t;
						}))//Mono<Product>
						.then();//Mono<Void>

	}

	@Override
	public Mono<Product> eraseProduct(int code) {

		return codProduct(code)//Mono<Product>
				.map(t -> {
					products.removeIf(p -> p.getCodProduct()==code);
					return t;
				});
	}

	@Override
	public Mono<Product> updateProduct(int code, double precio) {
		return codProduct(code)//Mono<Product>
				.map(t -> {
					t.setPrice(precio);
					
					return t;
				});
	}

}

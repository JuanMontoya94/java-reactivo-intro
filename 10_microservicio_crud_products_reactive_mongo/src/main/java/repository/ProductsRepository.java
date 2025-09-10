package repository;

import org.springframework.data.mongodb.repository.DeleteQuery;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductsRepository extends ReactiveMongoRepository<Product, Integer> {
	Flux<Product> findByCategory(String category);
	
	Mono<Void> deleteByName(String name);
	
	@DeleteQuery(value="{'price':{$lt:?0}}")
	Mono<Void> deleteprice(double priceMax);

}

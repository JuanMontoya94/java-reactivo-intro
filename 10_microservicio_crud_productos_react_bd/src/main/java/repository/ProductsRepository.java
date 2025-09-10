package repository;

import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.transaction.annotation.Transactional;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;


public interface ProductsRepository extends ReactiveCrudRepository<Product, Integer> {

	Flux<Product> findByCategory(String category);
	@Transactional
	@Modifying
	Mono<Void> deleteByName(String name);
	
	@Transactional
	@Modifying
	@Query(value="delete from products wehere price > ?")
	Mono<Void> deleteprice(double priceMax);
}

package runners;

import java.nio.channels.AcceptPendingException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.cglib.core.Block;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class TestRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		
		WebClient client = WebClient.create("Http://localhost:8000");
//		Flux<Product> flux = client 
//		.get()
//		.uri("/products")
//		.accept(MediaType.APPLICATION_JSON)
//		.retrieve()
//		.bodyToFlux(Product.class);
//		flux.subscribe(p -> System.out.println(p));
		
//		client
//		.post()
//		.uri("/up")
//		.body(Mono.just(new Product(200,"pasta","Alimentación",5.0,20)),Product.class)
//		.retrieve()
//		.bodyToMono(Void.class)
//		.doOnTerminate(() -> System.out.println("Se ha creado el producto"))
//		.block();
		
//		client
//		.delete()
//		.uri("/erase")
		
//		Mono<Product> monoFind = client
//		.get()
//		.uri("/products/180")
//		.accept(MediaType.APPLICATION_JSON)
//		.retrieve()
//		.bodyToMono(Product.class);
//		
//		monoFind.subscribe(p -> System.out.println(p));
//		monoFind.switchIfEmpty(Mono.just(new Product()).map(e -> {
//			System.out.println("No se ha encontrado el producto");
//			return e;
//		})).block();
		
	 client
	 .delete()
	 .uri("erase?code=102")
	 .accept(MediaType.APPLICATION_JSON)
	 .retrieve()
	 .onStatus(t -> t.is4xxClientError(), h -> {
		 System.out.println("No se encontro el producto");
		 return Mono.empty();
	 })
	 .bodyToMono(Product.class)
	 .subscribe(p -> System.out.println(p));
	 
		
	
	}

}

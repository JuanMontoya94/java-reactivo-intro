package service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import model.Element;
import reactor.core.publisher.Flux;

@Service
public class ElementServiceImpl implements ElementService {

	String url1="http://localhost:8000";
	String url2="http://localhost:9000";
	
	@Override
	public Flux<Element> maxPrice(double priceMax) {
		Flux<Element> flux1 = catalog(url1, "Store 1");
		Flux<Element> flux2 = catalog(url2, "Store 2");
		
		return Flux.merge(flux1, flux2) //Flux<Element> 
				.filter(e -> e.getPrice()<=priceMax);
	}
	
	private Flux<Element> catalog(String url,String store){
		WebClient client= WebClient.create(url);
		return client
		.get()
		.uri("/products")
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.bodyToFlux(Element.class)
		.map(e -> {
			e.setStore(store);
			return e;
		});
		
	}

	

}

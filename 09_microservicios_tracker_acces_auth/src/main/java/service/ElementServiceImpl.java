package service;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import model.Element;
import reactor.core.publisher.Flux;

@Service
public class ElementServiceImpl implements ElementService {

	String url1="http://localhost:8000";
	
	@Value("${user}")
	String user;
	
	@Value("${pass}")
	String pass;
	
	@Override
	public Flux<Element> maxPrice(double priceMax) {
		Flux<Element> flux1 = catalog(url1, "Store 1");
		
		return Flux.merge(flux1) //Flux<Element> 
				.filter(e -> e.getPrice()<=priceMax);
	}
	
	private Flux<Element> catalog(String url,String store){
		WebClient client= WebClient.create(url);
		return client
		.get()
		.uri("/products")
		.accept(MediaType.APPLICATION_JSON)
		.header("Authorization", "Basic " + getAuthorizationBase64(user, pass))
		.retrieve()
		.bodyToFlux(Element.class)
		.map(e -> {
			e.setStore(store);
			return e;
		});
		
	}
	
	private String getAuthorizationBase64(String user, String pass) {
		String credential=user+":"+pass;
		return Base64.getEncoder().encodeToString(credential.getBytes());
	}

	

}

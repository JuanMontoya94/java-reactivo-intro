package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import model.Element;
import reactor.core.publisher.Flux;

@Service
public class ElementServiceimpl implements ElementService {
	
	String url="http://localhost:8080";

	@Autowired
	WebClient client;
	
	@Override
	public Flux<Element> elementForPrice(double priceMax) {
		//WebClient client = WebClient.create(url);
		
		return client
				.get()
				.uri(url + "/elements/" + priceMax)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToFlux(Element.class);
	}

}

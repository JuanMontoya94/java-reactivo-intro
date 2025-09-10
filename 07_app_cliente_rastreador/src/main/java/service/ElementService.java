package service;

import model.Element;
import reactor.core.publisher.Flux;

public interface ElementService {
	
	Flux<Element> elementForPrice(double priceMax);

}

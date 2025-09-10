package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import model.Element;
import reactor.core.publisher.Flux;
import service.ElementService;

@RestController
public class ElementController {
	
	@Autowired
	ElementService elementService;
		
	@GetMapping(value = "elements/{price}")
	public ResponseEntity<Flux<Element>> elementsPrice(@PathVariable("price") double priceMax){
		return new ResponseEntity<>(elementService.maxPrice(priceMax),HttpStatus.OK);
	}

}

package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.spring6.context.webflux.IReactiveDataDriverContextVariable;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;

import service.ElementService;

@Controller
public class ElementsController {

	@Autowired
	ElementService elementService;
	
	@GetMapping(value = "search")
	public String search(@RequestParam("priceMax") double priceMax, Model model) {
		IReactiveDataDriverContextVariable reactive = new ReactiveDataDriverContextVariable(elementService.elementForPrice(priceMax),1);
		
		model.addAttribute("result", reactive);
		return "list";
	}
	
	@GetMapping(value = "/")
	public String init() {
		return "init";
	}
}

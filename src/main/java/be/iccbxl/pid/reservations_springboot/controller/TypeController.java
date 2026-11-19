package be.iccbxl.pid.reservations_springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import be.iccbxl.pid.reservations_springboot.model.Type;
import be.iccbxl.pid.reservations_springboot.service.TypeService;

@Controller
public class TypeController {
	private final TypeService service;

	public TypeController(TypeService service) {
		this.service = service;
	}

	@GetMapping("/types")
	public String index(Model model) {
		model.addAttribute("types", service.getAll());
		model.addAttribute("title", "Liste des types");

		return "type/index";
	}

	@GetMapping("/types/{id}")
	public String show(Model model, @PathVariable long id) {
		Type type = service.get(id);

		if (type == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Type introuvable");
		}

		model.addAttribute("type", type);
		model.addAttribute("title", "Fiche d'un type");

		return "type/show";
	}
}

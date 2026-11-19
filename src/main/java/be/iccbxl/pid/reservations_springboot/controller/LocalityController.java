package be.iccbxl.pid.reservations_springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import be.iccbxl.pid.reservations_springboot.model.Locality;
import be.iccbxl.pid.reservations_springboot.service.LocalityService;

@Controller
public class LocalityController {
	private final LocalityService service;

	public LocalityController(LocalityService service) {
		this.service = service;
	}

	@GetMapping("/localities")
	public String index(Model model) {
		model.addAttribute("localities", service.getAll());
		model.addAttribute("title", "Liste des localités");

		return "locality/index";
	}

	@GetMapping("/localities/{id}")
	public String show(Model model, @PathVariable long id) {
		Locality locality = service.get(id);

		if (locality == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Localité introuvable");
		}

		model.addAttribute("locality", locality);
		model.addAttribute("title", "Fiche d'une localité");

		return "locality/show";
	}
}

package be.iccbxl.pid.reservations_springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import be.iccbxl.pid.reservations_springboot.model.Representation;
import be.iccbxl.pid.reservations_springboot.service.RepresentationService;

@Controller
public class RepresentationController {
	private final RepresentationService service;

	public RepresentationController(RepresentationService service) {
		this.service = service;
	}

	@GetMapping("/representations")
	public String index(Model model) {
		model.addAttribute("representations", service.getAll());
		model.addAttribute("title", "Liste des representations");

		return "representation/index";
	}

	@GetMapping("/representations/{id}")
	public String show(Model model, @PathVariable long id) {
		Representation representation = service.get(id);

		if (representation == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Représentation introuvable");
		}

		model.addAttribute("representation", representation);
		model.addAttribute("date", representation.getSchedule().toLocalDate());
		model.addAttribute("heure", representation.getSchedule().toLocalTime());
		model.addAttribute("title", "Fiche d'une representation");

		return "representation/show";
	}
}

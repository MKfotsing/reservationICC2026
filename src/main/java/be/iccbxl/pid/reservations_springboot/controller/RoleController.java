package be.iccbxl.pid.reservations_springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import be.iccbxl.pid.reservations_springboot.model.Role;
import be.iccbxl.pid.reservations_springboot.service.RoleService;

@Controller
public class RoleController {
	private final RoleService service;

	public RoleController(RoleService service) {
		this.service = service;
	}

	@GetMapping("/roles")
	public String index(Model model) {
		model.addAttribute("roles", service.getAll());
		model.addAttribute("title", "Liste des rôles");

		return "role/index";
	}

	@GetMapping("/roles/{id}")
	public String show(Model model, @PathVariable long id) {
		Role role = service.get(id);

		if (role == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rôle introuvable");
		}

		model.addAttribute("role", role);
		model.addAttribute("title", "Fiche d'un rôle");

		return "role/show";
	}
}

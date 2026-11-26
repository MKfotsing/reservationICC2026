package be.iccbxl.pid.reservations_springboot.controller;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import be.iccbxl.pid.reservations_springboot.model.Artist;
import be.iccbxl.pid.reservations_springboot.model.ArtistType;
import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.service.ShowService;

@Controller
public class ShowController {
	private final ShowService service;

	public ShowController(ShowService service) {
		this.service = service;
	}

	@GetMapping("/shows")
	public String index(Model model) {
		model.addAttribute("shows", service.getAll());
		model.addAttribute("title", "Liste des spectacles");

		return "show/index";
	}

	@GetMapping("/shows/{id}")
	public String show(Model model, @PathVariable long id) {
		Show show = service.get(id);

		if (show == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Spectacle introuvable");
		}

		//Récupérer les artistes du spectacle et les grouper par type
		Map<String, ArrayList<Artist>> collaborateurs = new TreeMap<>();

		for (ArtistType at : show.getArtistTypes()) {
			String type = at.getType().getType();

			if (collaborateurs.get(type) == null) {
				collaborateurs.put(type, new ArrayList<>());
			}

			collaborateurs.get(type).add(at.getArtist());
		}

		model.addAttribute("collaborateurs", collaborateurs);
		model.addAttribute("show", show);
		model.addAttribute("title", "Fiche d'un spectacle");

		return "show/show";
	}
}

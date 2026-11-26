package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.iccbxl.pid.reservations_springboot.model.Location;
import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.repository.ShowRepository;

@Service
public class ShowService {
	private final ShowRepository repository;

	public ShowService(ShowRepository repository) {
		this.repository = repository;
	}

	// open-in-view=false : les listes liées doivent être chargées ici, avant l'affichage des templates
	@Transactional(readOnly = true)
	public List<Show> getAll() {
		List<Show> shows = repository.findAll();

		shows.forEach(show -> Hibernate.initialize(show.getRepresentations()));

		return shows;
	}

	@Transactional(readOnly = true)
	public Show get(long id) {
		Show show = repository.findById(id).orElse(null);

		if (show != null) {
			Hibernate.initialize(show.getRepresentations());
			Hibernate.initialize(show.getArtistTypes());
		}

		return show;
	}

	public void add(Show show) {
		repository.save(show);
	}

	public void update(long id, Show show) {
		repository.save(show);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}

	public List<Show> getFromLocation(Location location) {
		return repository.findByLocation(location);
	}
}

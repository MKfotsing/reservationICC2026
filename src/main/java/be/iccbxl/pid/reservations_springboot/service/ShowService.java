package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Location;
import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.repository.ShowRepository;

@Service
public class ShowService {
	private final ShowRepository repository;

	public ShowService(ShowRepository repository) {
		this.repository = repository;
	}

	public List<Show> getAll() {
		return repository.findAll();
	}

	public Show get(long id) {
		return repository.findById(id).orElse(null);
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

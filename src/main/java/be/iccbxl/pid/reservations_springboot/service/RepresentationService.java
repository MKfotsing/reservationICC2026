package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Location;
import be.iccbxl.pid.reservations_springboot.model.Representation;
import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.repository.RepresentationRepository;

@Service
public class RepresentationService {
	private final RepresentationRepository repository;

	public RepresentationService(RepresentationRepository repository) {
		this.repository = repository;
	}

	public List<Representation> getAll() {
		return repository.findAll();
	}

	public Representation get(long id) {
		return repository.findById(id).orElse(null);
	}

	public void add(Representation representation) {
		repository.save(representation);
	}

	public void update(long id, Representation representation) {
		repository.save(representation);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}

	public List<Representation> getFromLocation(Location location) {
		return repository.findByLocation(location);
	}

	public List<Representation> getFromShow(Show show) {
		return repository.findByShow(show);
	}
}

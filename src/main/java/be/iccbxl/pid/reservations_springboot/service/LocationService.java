package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Location;
import be.iccbxl.pid.reservations_springboot.repository.LocationRepository;

@Service
public class LocationService {
	private final LocationRepository repository;

	public LocationService(LocationRepository repository) {
		this.repository = repository;
	}

	public List<Location> getAll() {
		return repository.findAll();
	}

	public Location get(long id) {
		return repository.findById(id).orElse(null);
	}

	public void add(Location location) {
		repository.save(location);
	}

	public void update(long id, Location location) {
		repository.save(location);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}
}

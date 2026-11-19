package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Locality;
import be.iccbxl.pid.reservations_springboot.repository.LocalityRepository;

@Service
public class LocalityService {
	private final LocalityRepository repository;

	public LocalityService(LocalityRepository repository) {
		this.repository = repository;
	}

	public List<Locality> getAll() {
		return repository.findAll();
	}

	public Locality get(long id) {
		return repository.findById(id).orElse(null);
	}

	public void add(Locality locality) {
		repository.save(locality);
	}

	public void update(long id, Locality locality) {
		repository.save(locality);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}
}

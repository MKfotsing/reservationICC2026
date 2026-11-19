package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

	@Transactional(readOnly = true)
	public Locality get(long id) {
		Locality locality = repository.findById(id).orElse(null);

		// open-in-view=false : la liste des lieux doit être chargée ici, avant l'affichage du template
		if (locality != null) {
			Hibernate.initialize(locality.getLocations());
		}

		return locality;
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

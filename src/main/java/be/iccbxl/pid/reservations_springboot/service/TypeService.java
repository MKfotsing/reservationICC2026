package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.iccbxl.pid.reservations_springboot.model.Type;
import be.iccbxl.pid.reservations_springboot.repository.TypeRepository;

@Service
public class TypeService {
	private final TypeRepository repository;

	public TypeService(TypeRepository repository) {
		this.repository = repository;
	}

	public List<Type> getAll() {
		return repository.findAll();
	}

	@Transactional(readOnly = true)
	public Type get(long id) {
		Type type = repository.findById(id).orElse(null);

		// open-in-view=false : la liste des artistes doit être chargée ici, avant l'affichage du template
		if (type != null) {
			Hibernate.initialize(type.getArtists());
		}

		return type;
	}

	public void add(Type type) {
		repository.save(type);
	}

	public void update(long id, Type type) {
		repository.save(type);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}
}

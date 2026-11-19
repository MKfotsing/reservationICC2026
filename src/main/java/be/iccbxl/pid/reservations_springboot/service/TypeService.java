package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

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

	public Type get(long id) {
		return repository.findById(id).orElse(null);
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

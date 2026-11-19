package be.iccbxl.pid.reservations_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Role;
import be.iccbxl.pid.reservations_springboot.repository.RoleRepository;

@Service
public class RoleService {
	private final RoleRepository repository;

	public RoleService(RoleRepository repository) {
		this.repository = repository;
	}

	public List<Role> getAll() {
		return repository.findAll();
	}

	public Role get(long id) {
		return repository.findById(id).orElse(null);
	}

	public void add(Role role) {
		repository.save(role);
	}

	public void update(long id, Role role) {
		repository.save(role);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}
}

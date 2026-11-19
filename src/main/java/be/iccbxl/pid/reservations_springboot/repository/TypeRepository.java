package be.iccbxl.pid.reservations_springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import be.iccbxl.pid.reservations_springboot.model.Type;

public interface TypeRepository extends JpaRepository<Type, Long> {
	Type findByType(String type);
}

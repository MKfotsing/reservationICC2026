package be.iccbxl.pid.reservations_springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import be.iccbxl.pid.reservations_springboot.model.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
	Location findByDesignation(String designation);
	
}

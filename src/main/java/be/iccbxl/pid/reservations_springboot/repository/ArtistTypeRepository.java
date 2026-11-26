package be.iccbxl.pid.reservations_springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import be.iccbxl.pid.reservations_springboot.model.Artist;
import be.iccbxl.pid.reservations_springboot.model.ArtistType;

public interface ArtistTypeRepository extends JpaRepository<ArtistType, Long> {
	// Vrai si l'artiste participe à au moins un spectacle (table artist_type_show)
	boolean existsByArtistAndShowsIsNotEmpty(Artist artist);
}

package be.iccbxl.pid.reservations_springboot.service;

import java.util.ArrayList;
import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.iccbxl.pid.reservations_springboot.model.Artist;
import be.iccbxl.pid.reservations_springboot.model.Type;
import be.iccbxl.pid.reservations_springboot.repository.ArtistRepository;
import be.iccbxl.pid.reservations_springboot.repository.ArtistTypeRepository;

@Service
public class ArtistService {
	private final ArtistRepository artistRepository;
	private final ArtistTypeRepository artistTypeRepository;

	public ArtistService(ArtistRepository artistRepository, ArtistTypeRepository artistTypeRepository) {
		this.artistRepository = artistRepository;
		this.artistTypeRepository = artistTypeRepository;
	}
	
	public List<Artist> getAllArtists() {
		List<Artist> artists = new ArrayList<>();
		
		artistRepository.findAll().forEach(artists::add);
		
		return artists;
	}
	
	@Transactional(readOnly = true)
	public Artist getArtist(long id) {
		Artist artist = artistRepository.findById(id);

		// open-in-view=false : la liste des types doit être chargée ici, avant l'affichage du template
		if (artist != null) {
			Hibernate.initialize(artist.getTypes());
		}

		return artist;
	}
 
	public void addArtist(Artist artist) {
		artistRepository.save(artist);
	}
 
	public void updateArtist(long id, Artist artist) {
		artistRepository.save(artist);
	}
 
	/**
	 * Supprime l'artiste et renvoie true, ou renvoie false s'il est introuvable
	 * ou s'il participe encore à des spectacles (table artist_type_show).
	 */
	@Transactional
	public boolean deleteArtist(long id) {
		Artist artist = artistRepository.findById(id);

		if (artist == null || artistTypeRepository.existsByArtistAndShowsIsNotEmpty(artist)) {
			return false;
		}

		// Retirer d'abord ses liens dans artist_type (clé étrangère ON DELETE RESTRICT)
		for (Type type : new ArrayList<>(artist.getTypes())) {
			artist.removeType(type);
		}

		artistRepository.delete(artist);

		return true;
	}

}

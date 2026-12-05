package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.dto.PlatoDto;

public interface FavoritoService {

	List<PlatoDto> buscarMisFavoritos(Long idUsuario);
	
	PlatoDto guardarFavorito(Long idUsuario, Long idPlato);
	
	boolean eliminarFavorito(Long idUsuario, Long idPlato);
}

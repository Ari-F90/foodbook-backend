package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.dto.PlatoFormDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoFormDto;

public interface PlatoService {

	List<PlatoDto> buscarPlatos();

	PlatoDto buscarPlato(Long idPlato);

	List<PlatoDto> buscarMisPlatos(Long idUsuario);

	List<PlatoDto> buscarPlatosPublicados();

	List<PlatoDto> filtrarPlatosPublicadosPorNombre(String nombre);
	
	List<PlatoDto> filtrarPlatosPublicadosPorIngrediente(String nombre);
	
	List<PlatoDto> filtrarPlatosPublicadosPorUsuario(String username);

	PlatoDto crearPlato(PlatoFormDto platoFormDto);

	PlatoDto editarPlato(Long idPlato, PlatoFormDto platoFormDto);

	boolean borrarPlato(Long idPlato);

	PlatoDto moderarEstadoPlato(Long idPlato, String estado);
	
	List<QueCocinoDto> queCocinoHoy(QueCocinoFormDto queCocinoFormDto);
}

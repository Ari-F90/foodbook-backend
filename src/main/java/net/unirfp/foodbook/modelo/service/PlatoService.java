package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.dto.PlatoFormDto;
import net.unirfp.foodbook.modelo.entidades.Plato;

public interface PlatoService {

	List<Plato> buscarPlatos();

	Plato buscarPlato(Long idPlato);

	List<Plato> buscarPlatosPorUsuario(Long idUsuario);

	List<Plato> buscarPlatosPublicados();

	List<Plato> buscarPlatosPublicadosPorNombre(String nombre);

	Plato crearPlato(PlatoFormDto platoFormDto);

	Plato editarPlato(Long idPlato, PlatoFormDto platoFormDto);

	boolean borrarPlato(Long idPlato);

	Plato moderarEstadoPlato(Long idPlato, String estado);
}

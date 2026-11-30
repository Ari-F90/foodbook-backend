package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;

@Service
public class PlatoServiceImpl implements PlatoService {

	private PlatoRepository platoRepository;

	public PlatoServiceImpl(PlatoRepository platoRepository) {
		this.platoRepository = platoRepository;
	}

	@Override
	public List<Plato> buscarPlatos() {
		return this.platoRepository.findAll();
	}

	@Override
	public Plato buscarPlato(Long idPlato) {
		return this.platoRepository.findById(idPlato).orElse(null);
	}

	@Override
	public List<Plato> buscarPlatosPorUsuario(Long idUsuario) {
		return this.platoRepository.findByUsuarioIdUsuario(idUsuario);
	}

	@Override
	public List<Plato> buscarPlatosPublicados() {
		return this.platoRepository.findByEstado("PUBLICADO");
	}

	@Override
	public List<Plato> buscarPlatosPublicadosPorNombre(String nombre) {
		return this.platoRepository.findByEstadoAndNombreContainingIgnoreCase("PUBLICADO", nombre);
	}
}

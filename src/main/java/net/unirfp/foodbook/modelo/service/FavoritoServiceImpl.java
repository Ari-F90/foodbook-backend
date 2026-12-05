package net.unirfp.foodbook.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.entidades.Favorito;
import net.unirfp.foodbook.modelo.entidades.FavoritoId;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.FavoritoRepository;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Service
public class FavoritoServiceImpl implements FavoritoService {

	private FavoritoRepository favoritoRepository;
	private PlatoRepository platoRepository;
	private UsuarioRepository usuarioRepository;

	public FavoritoServiceImpl(FavoritoRepository favoritoRepository, PlatoRepository platoRepository,
			UsuarioRepository usuarioRepository) {
		this.favoritoRepository = favoritoRepository;
		this.platoRepository = platoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<PlatoDto> buscarMisFavoritos(Long idUsuario) {
		return this.favoritoRepository.findByUsuarioIdUsuario(idUsuario).stream()
				.map(favorito -> PlatoDto.convertA(favorito.getPlato())).toList();
	}

	@Override
	public PlatoDto guardarFavorito(Long idUsuario, Long idPlato) {
		Usuario usuario = this.usuarioRepository.findById(idUsuario)
				.orElse(null);

		Plato plato = this.platoRepository.findById(idPlato)
				.orElse(null);
		
		if (usuario == null || plato == null) {
		    return null;
		}

		FavoritoId favoritoId = new FavoritoId(idUsuario, idPlato);
		if (this.favoritoRepository.existsById(favoritoId)) {
			 return null;
		}

		Favorito favorito = Favorito.builder().favoritoId(favoritoId).usuario(usuario).plato(plato)
				.fecha(LocalDateTime.now()).build();

		this.favoritoRepository.save(favorito);
		return PlatoDto.convertA(plato);
	}

	@Override
	public boolean eliminarFavorito(Long idUsuario, Long idPlato) {

		FavoritoId favoritoId = new FavoritoId(idUsuario, idPlato);
		if (this.favoritoRepository.existsById(favoritoId)) {
			this.favoritoRepository.deleteById(favoritoId);
			return true;
		}
		return false;
	}
}

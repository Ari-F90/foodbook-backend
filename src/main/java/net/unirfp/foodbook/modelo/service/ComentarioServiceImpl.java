package net.unirfp.foodbook.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.dto.ComentarioDto;
import net.unirfp.foodbook.modelo.dto.ComentarioFormDto;
import net.unirfp.foodbook.modelo.entidades.Comentario;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.ComentarioRepository;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Service
public class ComentarioServiceImpl implements ComentarioService {

	private ComentarioRepository comentarioRepository;
	private PlatoRepository platoRepository;
	private UsuarioRepository usuarioRepository;

	public ComentarioServiceImpl(ComentarioRepository comentarioRepository, PlatoRepository platoRepository,
			UsuarioRepository usuarioRepository) {
		this.comentarioRepository = comentarioRepository;
		this.platoRepository = platoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<ComentarioDto> buscarComentariosPorPlato(Long idPlato) {
		return this.comentarioRepository.findByPlatoIdPlatoOrderByFechaDesc(idPlato).stream()
				.map(comentario -> ComentarioDto.convertA(comentario)).toList();
	}

	@Override
	public ComentarioDto crearComentario(ComentarioFormDto comentarioFormDto) {

		if (comentarioFormDto.idUsuario() == null || comentarioFormDto.idPlato() == null
				|| comentarioFormDto.valoracion() == null || comentarioFormDto.valoracion() < 1
				|| comentarioFormDto.valoracion() > 5 || comentarioFormDto.texto() == null
				|| comentarioFormDto.texto().isBlank()) {
			return null;
		}

		Usuario usuario = this.usuarioRepository.findById(comentarioFormDto.idUsuario()).orElse(null);

		Plato plato = this.platoRepository.findById(comentarioFormDto.idPlato()).orElse(null);

		if (usuario == null || plato == null) {
			return null;
		}

		if (this.comentarioRepository.existsByUsuarioIdUsuarioAndPlatoIdPlato(comentarioFormDto.idUsuario(),
				comentarioFormDto.idPlato())) {
			return null;
		}

		Comentario comentario = Comentario.builder().valoracion(comentarioFormDto.valoracion())
				.texto(comentarioFormDto.texto()).fecha(LocalDateTime.now()).usuario(usuario).plato(plato).build();

		this.comentarioRepository.save(comentario);
		return ComentarioDto.convertA(comentario);
	}

	@Override
	public boolean borrarComentario(Long idComentario) {

		Comentario comentario = this.comentarioRepository.findById(idComentario).orElse(null);

		if (comentario != null) {
			this.comentarioRepository.deleteById(idComentario);
			return true;
		}

		return false;
	}

	@Override
	public List<ComentarioDto> buscarComentarios() {
		return this.comentarioRepository.findAllByOrderByFechaDesc().stream().map(comentario -> ComentarioDto.convertA(comentario))
				.toList();
	}
}

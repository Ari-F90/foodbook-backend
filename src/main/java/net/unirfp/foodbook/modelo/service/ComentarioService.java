package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.dto.ComentarioDto;
import net.unirfp.foodbook.modelo.dto.ComentarioFormDto;

public interface ComentarioService {

	List<ComentarioDto> buscarComentariosPorPlato(Long idPlato);

	ComentarioDto crearComentario(ComentarioFormDto comentarioFormDto);
	
	boolean borrarComentario(Long idComentario);
	
	List<ComentarioDto> buscarComentarios();
}

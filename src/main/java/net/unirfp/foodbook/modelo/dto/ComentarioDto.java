package net.unirfp.foodbook.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.foodbook.modelo.entidades.Comentario;

public record ComentarioDto(Long idComentario, String username, Long idPlato, String nombrePlato, Integer valoracion,
		String texto, LocalDateTime fecha) {

	public static ComentarioDto convertA(Comentario comentario) {
		return new ComentarioDto(comentario.getIdComentario(), comentario.getUsuario().getUsername(),
				comentario.getPlato().getIdPlato(), comentario.getPlato().getNombre(), comentario.getValoracion(),
				comentario.getTexto(), comentario.getFecha());
	}
}

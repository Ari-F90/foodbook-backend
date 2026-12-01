package net.unirfp.foodbook.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.foodbook.modelo.entidades.Plato;

public record PlatoDto(Long idPlato, String nombre, String descripcion, String imagenUrl, Integer tiempoPreparacion,
		String ingredientes, String elaboracion, String estado, LocalDateTime fechaCreacion, Long idUsuario,
		String username, Long idCategoria, String nombreCategoria, Long idTipoCocina, String nombreTipoCocina) {

	public static PlatoDto convertA(Plato plato) {
		return new PlatoDto(plato.getIdPlato(), plato.getNombre(), plato.getDescripcion(), plato.getImagenUrl(),
				plato.getTiempoPreparacion(), plato.getIngredientes(), plato.getElaboracion(), plato.getEstado(),
				plato.getFechaCreacion(), plato.getUsuario().getIdUsuario(), plato.getUsuario().getUsername(),
				plato.getCategoria().getIdCategoria(), plato.getCategoria().getNombre(),
				plato.getTipoCocina().getIdTipoCocina(), plato.getTipoCocina().getNombre());
	}
}

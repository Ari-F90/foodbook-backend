package net.unirfp.foodbook.modelo.dto;

import java.util.List;

public record PlatoFormDto(String nombre, String descripcion, String imagenUrl, Integer tiempoPreparacion,
		List<IngredienteFormDto> ingredientes, String elaboracion, Long idUsuario,
		Long idCategoria,  Long idTipoCocina) {
}

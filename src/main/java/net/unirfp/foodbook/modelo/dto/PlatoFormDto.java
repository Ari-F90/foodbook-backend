package net.unirfp.foodbook.modelo.dto;


public record PlatoFormDto(String nombre, String descripcion, String imagenUrl, Integer tiempoPreparacion,
		String ingredientes, String elaboracion, Long idUsuario,
		Long idCategoria,  Long idTipoCocina) {
}

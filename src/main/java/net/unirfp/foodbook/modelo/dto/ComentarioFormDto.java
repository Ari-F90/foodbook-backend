package net.unirfp.foodbook.modelo.dto;


public record ComentarioFormDto(Long idUsuario, Long idPlato, Integer valoracion, String texto) {
}

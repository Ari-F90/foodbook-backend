package net.unirfp.foodbook.modelo.dto;

import java.math.BigDecimal;

import net.unirfp.foodbook.modelo.entidades.PlatoIngrediente;

public record PlatoIngredienteDto(Long idIngrediente, String nombre, BigDecimal cantidad, String unidad) {

	public static PlatoIngredienteDto convertA(PlatoIngrediente platoIngrediente) {
		return new PlatoIngredienteDto(platoIngrediente.getIngrediente().getIdIngrediente(), platoIngrediente.getIngrediente().getNombre(), platoIngrediente.getCantidad(), platoIngrediente.getUnidad());
	}
}

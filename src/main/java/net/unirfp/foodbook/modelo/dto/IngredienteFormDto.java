package net.unirfp.foodbook.modelo.dto;

import java.math.BigDecimal;

public record IngredienteFormDto(Long idIngrediente, BigDecimal cantidad, String unidad) {
}

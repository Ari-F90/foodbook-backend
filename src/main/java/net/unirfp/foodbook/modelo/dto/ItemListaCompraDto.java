package net.unirfp.foodbook.modelo.dto;

import java.math.BigDecimal;

public record ItemListaCompraDto(String ingrediente, BigDecimal cantidad, String unidad) {
}
package net.unirfp.foodbook.modelo.dto;

import java.util.List;


public record QueCocinoDto(PlatoDto platoDto, Integer porcentaje, List<String> ingredientesFaltantes) {
}
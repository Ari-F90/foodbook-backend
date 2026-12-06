package net.unirfp.foodbook.modelo.dto;

import java.time.LocalDate;
import java.util.List;

import net.unirfp.foodbook.modelo.entidades.Menu;

public record MenuDto(Long idMenu, String nombre, LocalDate fechaInicio, List<MenuPlatoDto> mPlatosDto) {

	public static MenuDto convertA(Menu menu) {
		List<MenuPlatoDto> mPlatosDto = menu.getPlatos().stream().map(mp -> MenuPlatoDto.convertA(mp)).toList();
		return new MenuDto(menu.getIdMenu(), menu.getNombre(), menu.getFechaInicio(), mPlatosDto);
	}
}

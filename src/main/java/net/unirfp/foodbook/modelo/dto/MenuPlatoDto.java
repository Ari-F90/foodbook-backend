package net.unirfp.foodbook.modelo.dto;

import net.unirfp.foodbook.modelo.entidades.MenuPlato;

public record MenuPlatoDto(Integer dia, String momento, Long idPlato, String nombrePlato) {

	public static MenuPlatoDto convertA(MenuPlato menuPlato) {
		return new MenuPlatoDto(menuPlato.getMenuPlatoId().getDia(), menuPlato.getMenuPlatoId().getMomento(),
				menuPlato.getPlato().getIdPlato(), menuPlato.getPlato().getNombre());
	}
}

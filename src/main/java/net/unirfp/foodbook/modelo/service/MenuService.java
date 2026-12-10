package net.unirfp.foodbook.modelo.service;

import java.time.LocalDate;
import java.util.List;

import net.unirfp.foodbook.modelo.dto.ItemListaCompraDto;
import net.unirfp.foodbook.modelo.dto.MenuDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoFormDto;

public interface MenuService {

	MenuDto verMenuSemana(Long idUsuario, LocalDate fechaLunes);

	MenuPlatoDto agregarPlatoAMenu(Long idMenu, MenuPlatoFormDto menuPlatoFormDto);

	boolean quitarPlatoDeMenu(Long idMenu, Integer dia, String momento);
	
	List<ItemListaCompraDto> generarListaCompra(Long idMenu);
}

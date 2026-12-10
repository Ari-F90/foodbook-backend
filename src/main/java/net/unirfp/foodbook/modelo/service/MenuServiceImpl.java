package net.unirfp.foodbook.modelo.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import net.unirfp.foodbook.modelo.dto.ItemListaCompraDto;
import net.unirfp.foodbook.modelo.dto.MenuDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoFormDto;
import net.unirfp.foodbook.modelo.entidades.Ingrediente;
import net.unirfp.foodbook.modelo.entidades.Menu;
import net.unirfp.foodbook.modelo.entidades.MenuPlato;
import net.unirfp.foodbook.modelo.entidades.MenuPlatoId;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.entidades.PlatoIngrediente;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.MenuPlatoRepository;
import net.unirfp.foodbook.modelo.repository.MenuRepository;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Slf4j
@Service
public class MenuServiceImpl implements MenuService {

	private MenuRepository menuRepository;
	private MenuPlatoRepository menuPlatoRepository;
	private PlatoRepository platoRepository;
	private UsuarioRepository usuarioRepository;

	public MenuServiceImpl(MenuRepository menuRepository, MenuPlatoRepository menuPlatoRepository,
			PlatoRepository platoRepository, UsuarioRepository usuarioRepository) {
		this.menuRepository = menuRepository;
		this.menuPlatoRepository = menuPlatoRepository;
		this.platoRepository = platoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public MenuDto verMenuSemana(Long idUsuario, LocalDate fechaLunes) {
		if (fechaLunes.getDayOfWeek() != DayOfWeek.MONDAY) {
			return null;
		}

		Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);

		if (usuario == null) {
			return null;
		}

		Menu menu = this.menuRepository.findByUsuarioIdUsuarioAndFechaInicio(idUsuario, fechaLunes);

		if (menu == null) {
			menu = Menu.builder().nombre("Semana del " + fechaLunes).fechaInicio(fechaLunes)
					.fechaCreacion(LocalDateTime.now()).usuario(usuario).build();
			this.menuRepository.save(menu);
		}
		return MenuDto.convertA(menu);
	}

	@Override
	public MenuPlatoDto agregarPlatoAMenu(Long idMenu, MenuPlatoFormDto menuPlatoFormDto) {
		if (menuPlatoFormDto.dia() == null || menuPlatoFormDto.dia() < 1 || menuPlatoFormDto.dia() > 7
				|| (!"COMIDA".equals(menuPlatoFormDto.momento()) && !"CENA".equals(menuPlatoFormDto.momento()))) {
			return null;
		}
		if (menuPlatoFormDto.idPlato() == null) {
			return null;
		}

		Menu menu = this.menuRepository.findById(idMenu).orElse(null);
		Plato plato = this.platoRepository.findById(menuPlatoFormDto.idPlato()).orElse(null);
		if (menu == null || plato == null) {
			return null;
		}

		MenuPlatoId menuPlatoId = new MenuPlatoId(idMenu, menuPlatoFormDto.dia(), menuPlatoFormDto.momento());

		MenuPlato menuPlato = this.menuPlatoRepository.findById(menuPlatoId).orElse(null);

		if (menuPlato == null) {
			menuPlato = MenuPlato.builder().menuPlatoId(menuPlatoId).menu(menu).plato(plato).build();
		} else {
			menuPlato.setPlato(plato);
		}

		try {
			this.menuPlatoRepository.save(menuPlato);
			return MenuPlatoDto.convertA(menuPlato);
		} catch (Exception e) {
			log.error("No se ha podido guardar el plato en el menú: {}", e.getMessage());
			return null;
		}
	}

	@Override
	public boolean quitarPlatoDeMenu(Long idMenu, Integer dia, String momento) {
		MenuPlato menuPlato = this.menuPlatoRepository.findById(new MenuPlatoId(idMenu, dia, momento)).orElse(null);
		if (menuPlato == null) {
			return false;
		}
		this.menuPlatoRepository.delete(menuPlato);
		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ItemListaCompraDto> generarListaCompra(Long idMenu) {
		Menu menu = this.menuRepository.findById(idMenu).orElse(null);
		if (menu == null) {
			return null;
		}

		Map<String, ItemListaCompraDto> mapaLista = new TreeMap<>();
		for (MenuPlato mPlato : menu.getPlatos()) {
			for (PlatoIngrediente pIngrediente : mPlato.getPlato().getIngredientes()) {
				Ingrediente ingrediente = pIngrediente.getIngrediente();
				if (ingrediente.getBasico())
					continue;

				String clave = ingrediente.getNombre() + "-" + pIngrediente.getUnidad();
				ItemListaCompraDto objetoLista = mapaLista.get(clave);
				if (objetoLista == null) {
					mapaLista.put(clave, new ItemListaCompraDto(ingrediente.getNombre(), pIngrediente.getCantidad(),
							pIngrediente.getUnidad()));
				} else if (objetoLista.cantidad() != null && pIngrediente.getCantidad() != null) {
					mapaLista.put(clave, new ItemListaCompraDto(ingrediente.getNombre(),
							objetoLista.cantidad().add(pIngrediente.getCantidad()), pIngrediente.getUnidad()));
				}
			}
		}
		return new ArrayList<>(mapaLista.values());
	}
}

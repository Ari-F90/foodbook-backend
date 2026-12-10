package net.unirfp.foodbook.restcontroller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.ItemListaCompraDto;
import net.unirfp.foodbook.modelo.dto.MenuDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoDto;
import net.unirfp.foodbook.modelo.dto.MenuPlatoFormDto;
import net.unirfp.foodbook.modelo.service.MenuService;

@RestController
@RequestMapping("/menus")
@CrossOrigin(origins = "*")
public class MenuRestController {

	private MenuService menuService;

	public MenuRestController(MenuService menuService) {
		this.menuService = menuService;
	}

	@GetMapping("/usuario/{idUsuario}/semana/{fechaLunes}")
	public ResponseEntity<?> verMenuSemana(@PathVariable Long idUsuario,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaLunes) {
		MenuDto menuDto = this.menuService.verMenuSemana(idUsuario, fechaLunes);
		if (menuDto != null) {
			return new ResponseEntity<MenuDto>(menuDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("Fecha no válida o el usuario no existe", HttpStatusCode.valueOf(400));
	}

	@PutMapping("/{idMenu}/platos")
	public ResponseEntity<?> agregarPlatoAMenu(@PathVariable Long idMenu,
			@RequestBody MenuPlatoFormDto menuPlatoFormDto) {
		MenuPlatoDto menuPlatoDto = this.menuService.agregarPlatoAMenu(idMenu, menuPlatoFormDto);
		if (menuPlatoDto != null) {
			return new ResponseEntity<MenuPlatoDto>(menuPlatoDto, HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No se ha podido agregar el plato al menu", HttpStatusCode.valueOf(400));
		}
	}

	@DeleteMapping("/{idMenu}/platos/{dia}/{momento}")
	public ResponseEntity<String> quitarPlatoDeMenu(@PathVariable Long idMenu, @PathVariable Integer dia,
			@PathVariable String momento) {
		boolean borradoOk = this.menuService.quitarPlatoDeMenu(idMenu, dia, momento);
		if (borradoOk) {
			return new ResponseEntity<String>("Plato borrado del menu con éxito", HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No existe el plato en el menu", HttpStatusCode.valueOf(404));
		}
	}
	
	@GetMapping("/{idMenu}/lista-compra")
	public ResponseEntity<?> generarListaCompra(@PathVariable Long idMenu) {
		List<ItemListaCompraDto> lista = this.menuService.generarListaCompra(idMenu);
		if (lista != null) {
			return new ResponseEntity<List<ItemListaCompraDto>>(lista, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("Menú no encontrado", HttpStatusCode.valueOf(404));
	}
}

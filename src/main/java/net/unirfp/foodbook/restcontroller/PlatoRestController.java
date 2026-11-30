package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.service.PlatoService;

@RestController
@RequestMapping("/platos")
@CrossOrigin(origins = "*")
public class PlatoRestController {

	private PlatoService platoService;

	public PlatoRestController(PlatoService platoService) {
		this.platoService = platoService;
	}

	@GetMapping("/todos")
	public ResponseEntity<List<PlatoDto>> buscarPlatos() {
		List<PlatoDto> platos = platoService.buscarPlatos().stream().map(plato -> PlatoDto.convertA(plato)).toList();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/{idPlato}")
	public ResponseEntity<?> buscarPlato(@PathVariable Long idPlato) {
		Plato plato = this.platoService.buscarPlato(idPlato);
		if (plato != null) {
			PlatoDto platoDto = PlatoDto.convertA(plato);
			return new ResponseEntity<PlatoDto>(platoDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No existe el plato", HttpStatusCode.valueOf(404));
	}

	@GetMapping("/usuario/{idUsuario}")
	public ResponseEntity<List<PlatoDto>> buscarPlatosPorUsuario(@PathVariable Long idUsuario) {
		List<PlatoDto> platos = this.platoService.buscarPlatosPorUsuario(idUsuario).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/publicados")
	public ResponseEntity<List<PlatoDto>> buscarPlatosPublicados() {
		List<PlatoDto> platos = this.platoService.buscarPlatosPublicados().stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/nombre/{nombre}")
	public ResponseEntity<List<PlatoDto>> buscarPlatosPublicadosPorNombre(@PathVariable String nombre) {
		List<PlatoDto> platos = this.platoService.buscarPlatosPublicadosPorNombre(nombre).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

}

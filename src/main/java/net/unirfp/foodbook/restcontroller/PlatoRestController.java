package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.dto.PlatoFormDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoFormDto;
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
		List<PlatoDto> platos = platoService.buscarPlatos();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/{idPlato}")
	public ResponseEntity<?> buscarPlato(@PathVariable Long idPlato) {
		PlatoDto platoDto = this.platoService.buscarPlato(idPlato);
		if (platoDto != null) {
			return new ResponseEntity<PlatoDto>(platoDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No existe el plato", HttpStatusCode.valueOf(404));
	}

	@GetMapping("/usuario/{idUsuario}")
	public ResponseEntity<List<PlatoDto>> buscarMisPlatos(@PathVariable Long idUsuario) {
		List<PlatoDto> platos = this.platoService.buscarMisPlatos(idUsuario);
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/publicados")
	public ResponseEntity<List<PlatoDto>> buscarPlatosPublicados() {
		List<PlatoDto> platos = this.platoService.buscarPlatosPublicados();
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/filtro/nombre/{nombre}")
	public ResponseEntity<List<PlatoDto>> filtrarPlatosPublicadosPorNombre(@PathVariable String nombre) {
		List<PlatoDto> platos = this.platoService.filtrarPlatosPublicadosPorNombre(nombre);
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/filtro/ingrediente/{nombre}")
	public ResponseEntity<List<PlatoDto>> filtrarPlatosPublicadosPorIngrediente(@PathVariable String nombre) {
		List<PlatoDto> platos = this.platoService.filtrarPlatosPublicadosPorIngrediente(nombre);
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/filtro/usuario/{nombre}")
	public ResponseEntity<List<PlatoDto>> filtrarPlatosPublicadosPorUsuario(@PathVariable String nombre) {
		List<PlatoDto> platos = this.platoService.filtrarPlatosPublicadosPorUsuario(nombre);
		return new ResponseEntity<List<PlatoDto>>(platos, HttpStatusCode.valueOf(200));
	}

	@PostMapping
	public ResponseEntity<?> crearPlato(@RequestBody PlatoFormDto platoFormDto) {
		PlatoDto plato = this.platoService.crearPlato(platoFormDto);
		if (plato != null) {
			return new ResponseEntity<PlatoDto>(plato, HttpStatusCode.valueOf(201));
		} else {
			return new ResponseEntity<String>("No se ha podido insertar el plato", HttpStatusCode.valueOf(400));
		}
	}
	
	@PutMapping("/{idPlato}")
	public ResponseEntity<?> editarPlato(@PathVariable Long idPlato, @RequestBody PlatoFormDto platoFormDto) {
		PlatoDto plato = this.platoService.editarPlato(idPlato, platoFormDto);
		if (plato != null) {
			return new ResponseEntity<PlatoDto>(plato, HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No se ha podido editar el plato", HttpStatusCode.valueOf(400));
		}
	}
	
	@DeleteMapping("/{idPlato}")
	public ResponseEntity<String> borrarPlato(@PathVariable Long idPlato) {
		boolean borradoOk = this.platoService.borrarPlato(idPlato);
		if (borradoOk) {
			return new ResponseEntity<String>("Plato borrado con éxito", HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No existe el plato", HttpStatusCode.valueOf(404));
		}
	}
	
	@PatchMapping("/{idPlato}/estado/{estado}")
	public ResponseEntity<?> moderarEstadoPlato(@PathVariable Long idPlato, @PathVariable String estado) {
		PlatoDto plato = this.platoService.moderarEstadoPlato(idPlato, estado);
		if (plato != null) {
			return new ResponseEntity<PlatoDto>(plato, HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("Error al modificar el estado", HttpStatusCode.valueOf(400));
		}
	}
	
	@PostMapping("/que-cocino")
	public ResponseEntity<?> queCocinoHoy(@RequestBody QueCocinoFormDto queCocinoFormDto) {
		List<QueCocinoDto> listaQueCocinoDto = this.platoService.queCocinoHoy(queCocinoFormDto);
		if (listaQueCocinoDto != null) {
			return new ResponseEntity<List<QueCocinoDto>>(listaQueCocinoDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("Hay que enviar al menos un ingrediente", HttpStatusCode.valueOf(400));
	}
}

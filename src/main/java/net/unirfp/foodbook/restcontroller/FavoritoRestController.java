package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.service.FavoritoService;


@RestController
@RequestMapping("/favoritos")
@CrossOrigin(origins = "*")
public class FavoritoRestController {

	private FavoritoService favoritoService;

	public FavoritoRestController(FavoritoService favoritoService) {
		this.favoritoService = favoritoService;
	}

	@GetMapping("/{idUsuario}")
	public ResponseEntity<List<PlatoDto>> buscarMisFavoritos(@PathVariable Long idUsuario) {
		List<PlatoDto> favoritos = this.favoritoService.buscarMisFavoritos(idUsuario);
		return new ResponseEntity<List<PlatoDto>>(favoritos, HttpStatusCode.valueOf(200));
	}

	@PostMapping("/guardar/{idUsuario}/{idPlato}")
	public ResponseEntity<?> guardarFavorito(@PathVariable Long idUsuario, @PathVariable Long idPlato) {
		PlatoDto platoDto = this.favoritoService.guardarFavorito(idUsuario, idPlato);
		if (platoDto != null) {
			return new ResponseEntity<PlatoDto>(platoDto, HttpStatusCode.valueOf(201));
		} else {
			return new ResponseEntity<String>("No se ha podido guardar como favorito", HttpStatusCode.valueOf(400));
		}
	}
	
	@DeleteMapping("/eliminar/{idUsuario}/{idPlato}")
	public ResponseEntity<String> eliminarFavorito(@PathVariable Long idUsuario, @PathVariable Long idPlato) {
		boolean borradoOk = this.favoritoService.eliminarFavorito(idUsuario, idPlato);
		if (borradoOk) {
			return new ResponseEntity<String>("Plato eliminado de favoritos con éxito", HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No existe el plato como favorito", HttpStatusCode.valueOf(404));
		}
	}
}

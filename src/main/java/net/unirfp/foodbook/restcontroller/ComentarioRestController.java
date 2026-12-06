package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.ComentarioDto;
import net.unirfp.foodbook.modelo.dto.ComentarioFormDto;
import net.unirfp.foodbook.modelo.service.ComentarioService;

@RestController
@RequestMapping("/comentarios")
@CrossOrigin(origins = "*")
public class ComentarioRestController {

	private ComentarioService comentarioService;

	public ComentarioRestController(ComentarioService comentarioService) {
		this.comentarioService = comentarioService;
	}

	@GetMapping("/plato/{idPlato}")
	public ResponseEntity<List<ComentarioDto>> buscarComentariosPorPlato(@PathVariable Long idPlato) {
		List<ComentarioDto> comentarios = this.comentarioService.buscarComentariosPorPlato(idPlato);
		return new ResponseEntity<List<ComentarioDto>>(comentarios, HttpStatusCode.valueOf(200));
	}

	@PostMapping
	public ResponseEntity<?> crearComentario(@RequestBody ComentarioFormDto comentarioFormDto) {
		ComentarioDto comentarioDto = this.comentarioService.crearComentario(comentarioFormDto);
		if (comentarioDto != null) {
			return new ResponseEntity<ComentarioDto>(comentarioDto, HttpStatusCode.valueOf(201));
		} else {
			return new ResponseEntity<String>("No se ha podido crear el comentario", HttpStatusCode.valueOf(400));
		}
	}

	@DeleteMapping("/{idComentario}")
	public ResponseEntity<String> borrarComentario(@PathVariable Long idComentario) {
		boolean borradoOk = this.comentarioService.borrarComentario(idComentario);
		if (borradoOk) {
			return new ResponseEntity<String>("Comentario eliminado con éxito", HttpStatusCode.valueOf(200));
		} else {
			return new ResponseEntity<String>("No existe el comentario", HttpStatusCode.valueOf(404));
		}
	}
	
	@GetMapping
	public ResponseEntity<List<ComentarioDto>> buscarComentarios() {
		List<ComentarioDto> comentarios = this.comentarioService.buscarComentarios();
		return new ResponseEntity<List<ComentarioDto>>(comentarios, HttpStatusCode.valueOf(200));
	}
}

package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.UsuarioDto;
import net.unirfp.foodbook.modelo.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioRestController {

	private UsuarioService usuarioService;

	public UsuarioRestController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping
	public ResponseEntity<List<UsuarioDto>> buscarUsuarios() {
		List<UsuarioDto> usuarios = usuarioService.buscarUsuarios();
		return new ResponseEntity<List<UsuarioDto>>(usuarios, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/{idUsuario}")
	public ResponseEntity<?> buscarUsuario(@PathVariable Long idUsuario) {
		UsuarioDto usuarioDto = this.usuarioService.buscarUsuario(idUsuario);
		if (usuarioDto != null) {
			return new ResponseEntity<UsuarioDto>(usuarioDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No existe el usuario", HttpStatusCode.valueOf(404));
	}
	
	@PutMapping("/{idUsuario}/roles/{idRol}")
	public ResponseEntity<?> agregarRol(@PathVariable Long idUsuario, @PathVariable Long idRol) {
		UsuarioDto usuarioDto = this.usuarioService.agregarRol(idUsuario, idRol);
		if (usuarioDto != null) {
			return new ResponseEntity<UsuarioDto>(usuarioDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No se ha podido agregar el rol", HttpStatusCode.valueOf(400));
	}
	
	@DeleteMapping("/{idUsuario}/roles/{idRol}")
	public ResponseEntity<?> quitarRol(@PathVariable Long idUsuario, @PathVariable Long idRol) {
		UsuarioDto usuarioDto = this.usuarioService.quitarRol(idUsuario, idRol);
		if (usuarioDto != null) {
			return new ResponseEntity<UsuarioDto>(usuarioDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No se ha podido quitar el rol", HttpStatusCode.valueOf(400));
	}

}

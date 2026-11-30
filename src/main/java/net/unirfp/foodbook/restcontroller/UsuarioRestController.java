package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.dto.UsuarioDto;
import net.unirfp.foodbook.modelo.entidades.Usuario;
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
		List<UsuarioDto> usuarios = usuarioService.buscarUsuarios().stream()
				.map(usuario -> UsuarioDto.convertA(usuario)).toList();
		return new ResponseEntity<List<UsuarioDto>>(usuarios, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/{idUsuario}")
	public ResponseEntity<?> buscarUsuario(@PathVariable Long idUsuario) {
		Usuario usuario = this.usuarioService.buscarUsuario(idUsuario);
		if (usuario != null) {
			UsuarioDto usuarioDto = UsuarioDto.convertA(usuario);
			return new ResponseEntity<UsuarioDto>(usuarioDto, HttpStatusCode.valueOf(200));
		}
		return new ResponseEntity<String>("No existe el usuario", HttpStatusCode.valueOf(404));
	}

}

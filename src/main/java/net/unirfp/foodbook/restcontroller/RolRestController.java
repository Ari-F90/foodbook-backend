package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.entidades.Rol;
import net.unirfp.foodbook.modelo.service.RolService;

@RestController
@RequestMapping("/roles")
@CrossOrigin(origins = "*")
public class RolRestController {

	private RolService rolService;

	public RolRestController(RolService rolService) {
		this.rolService = rolService;
	}

	@GetMapping
	public ResponseEntity<List<Rol>> buscarRoles() {
		List<Rol> roles = this.rolService.buscarRoles();
		return new ResponseEntity<List<Rol>>(roles, HttpStatusCode.valueOf(200));
	}

}

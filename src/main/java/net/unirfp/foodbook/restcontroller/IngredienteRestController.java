package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.entidades.Ingrediente;
import net.unirfp.foodbook.modelo.service.IngredienteService;

@RestController
@RequestMapping("/ingredientes")
@CrossOrigin(origins = "*")
public class IngredienteRestController {

	private IngredienteService ingredienteService;

	public IngredienteRestController(IngredienteService ingredienteService) {
		this.ingredienteService = ingredienteService;
	}

	@GetMapping
	public ResponseEntity<List<Ingrediente>> buscarIngredientes() {
		List<Ingrediente> ingredientes = this.ingredienteService.buscarIngredientes();
		return new ResponseEntity<List<Ingrediente>>(ingredientes, HttpStatusCode.valueOf(200));
	}

}

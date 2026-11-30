package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.entidades.TipoCocina;
import net.unirfp.foodbook.modelo.service.TipoCocinaService;

@RestController
@RequestMapping("/tipos-cocina")
@CrossOrigin(origins = "*")
public class TipoCocinaRestController {

	private TipoCocinaService tipoCocinaService;

	public TipoCocinaRestController(TipoCocinaService tipoCocinaService) {
		this.tipoCocinaService = tipoCocinaService;
	}

	@GetMapping
	public ResponseEntity<List<TipoCocina>> buscarTiposCocina() {
		List<TipoCocina> tiposCocina = this.tipoCocinaService.buscarTiposCocina();
		return new ResponseEntity<List<TipoCocina>>(tiposCocina, HttpStatusCode.valueOf(200));
	}

}

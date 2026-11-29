package net.unirfp.foodbook.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.foodbook.modelo.entidades.Categoria;
import net.unirfp.foodbook.modelo.service.CategoriaService;

@RestController
@RequestMapping("/categorias")
@CrossOrigin(origins = "*")
public class CategoriaRestController {
	
	private CategoriaService categoriaService;
	
	public CategoriaRestController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}
	
	@GetMapping
	public List<Categoria> buscarCategorias(){
		return categoriaService.buscarCategorias();
	}
	

}

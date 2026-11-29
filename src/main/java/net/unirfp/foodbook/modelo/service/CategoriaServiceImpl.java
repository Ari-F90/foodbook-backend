package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.Categoria;
import net.unirfp.foodbook.modelo.repository.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService{
	
private CategoriaRepository categoriaRepository;
	
	public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
		this.categoriaRepository = categoriaRepository;
	}

	@Override
	public List<Categoria> buscarCategorias() {
		return this.categoriaRepository.findAll();
	}
	

}

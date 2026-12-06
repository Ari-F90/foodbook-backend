package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.Ingrediente;
import net.unirfp.foodbook.modelo.repository.IngredienteRepository;

@Service
public class IngredienteServiceImpl implements IngredienteService {

	private IngredienteRepository ingredienteRepository;

	public IngredienteServiceImpl(IngredienteRepository ingredienteRepository) {
		this.ingredienteRepository = ingredienteRepository;
	}

	@Override
	public List<Ingrediente> buscarIngredientes() {
		return this.ingredienteRepository.findAll(Sort.by("nombre"));
	}
}

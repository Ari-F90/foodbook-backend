package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.TipoCocina;
import net.unirfp.foodbook.modelo.repository.TipoCocinaRepository;

@Service
public class TipoCocinaServiceImpl implements TipoCocinaService{

private TipoCocinaRepository tipoCocinaRepository;
	
	public TipoCocinaServiceImpl(TipoCocinaRepository tipoCocinaRepository) {
		this.tipoCocinaRepository = tipoCocinaRepository;
	}

	@Override
	public List<TipoCocina> buscarTiposCocina() {
		return this.tipoCocinaRepository.findAll();
	}
	
	

}

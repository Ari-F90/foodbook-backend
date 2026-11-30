package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.Rol;
import net.unirfp.foodbook.modelo.repository.RolRepository;

@Service
public class RolServiceImpl implements RolService {

	private RolRepository rolRepository;

	public RolServiceImpl(RolRepository rolRepository) {
		this.rolRepository = rolRepository;
	}

	@Override
	public List<Rol> buscarRoles() {
		return this.rolRepository.findAll();
	}
}

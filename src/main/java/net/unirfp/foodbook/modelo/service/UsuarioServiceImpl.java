package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;


@Service
public class UsuarioServiceImpl implements UsuarioService{

private UsuarioRepository usuarioRepository;
	
	public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<Usuario> buscarUsuarios() {
		return this.usuarioRepository.findAll();
	}

	@Override
	public Usuario buscarUsuario(Long idUsuario) {
		return this.usuarioRepository.findById(idUsuario).orElse(null);
	}
}

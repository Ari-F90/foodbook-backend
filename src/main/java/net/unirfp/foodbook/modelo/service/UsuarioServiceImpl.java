package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.dto.UsuarioDto;

import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

	private UsuarioRepository usuarioRepository;

	public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<UsuarioDto> buscarUsuarios() {
		return this.usuarioRepository.findAll().stream().map(usuario -> UsuarioDto.convertA(usuario)).toList();
	}

	@Override
	public UsuarioDto buscarUsuario(Long idUsuario) {
		return this.usuarioRepository.findById(idUsuario).map(usuario -> UsuarioDto.convertA(usuario)).orElse(null);
	}
}

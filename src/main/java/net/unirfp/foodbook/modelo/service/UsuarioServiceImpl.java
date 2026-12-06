package net.unirfp.foodbook.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.foodbook.modelo.dto.UsuarioDto;
import net.unirfp.foodbook.modelo.entidades.Rol;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.RolRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

	private UsuarioRepository usuarioRepository;
	private RolRepository rolRepository;

	public UsuarioServiceImpl(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
		this.usuarioRepository = usuarioRepository;
		this.rolRepository = rolRepository;
	}

	@Override
	public List<UsuarioDto> buscarUsuarios() {
		return this.usuarioRepository.findAll().stream().map(usuario -> UsuarioDto.convertA(usuario)).toList();
	}

	@Override
	public UsuarioDto buscarUsuario(Long idUsuario) {
		return this.usuarioRepository.findById(idUsuario).map(usuario -> UsuarioDto.convertA(usuario)).orElse(null);
	}

	@Override
	public UsuarioDto agregarRol(Long idUsuario, Long idRol) {
		Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
		Rol rol = this.rolRepository.findById(idRol).orElse(null);

		if (usuario == null || rol == null || usuario.getRoles().contains(rol)) {
			return null;
		}

		usuario.getRoles().add(rol);
		this.usuarioRepository.save(usuario);
		return UsuarioDto.convertA(usuario);
	}

	@Override
	public UsuarioDto quitarRol(Long idUsuario, Long idRol) {
		Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
		Rol rol = this.rolRepository.findById(idRol).orElse(null);

		if (usuario == null || rol == null || !usuario.getRoles().contains(rol) || usuario.getRoles().size() == 1) {
			return null;
		}

		usuario.getRoles().remove(rol);
		this.usuarioRepository.save(usuario);
		return UsuarioDto.convertA(usuario);
	}
}

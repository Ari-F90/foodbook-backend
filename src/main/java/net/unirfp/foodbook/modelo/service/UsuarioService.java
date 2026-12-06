package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.dto.UsuarioDto;

public interface UsuarioService {

	List<UsuarioDto> buscarUsuarios();

	UsuarioDto buscarUsuario(Long idUsuario);

	UsuarioDto agregarRol(Long idUsuario, Long idRol);

	UsuarioDto quitarRol(Long idUsuario, Long idRol);

}

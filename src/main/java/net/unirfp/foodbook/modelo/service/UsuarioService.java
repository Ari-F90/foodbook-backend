package net.unirfp.foodbook.modelo.service;

import java.util.List;

import net.unirfp.foodbook.modelo.entidades.Usuario;

public interface UsuarioService {

	List<Usuario> buscarUsuarios();

	Usuario buscarUsuario(Long idUsuario);

}

package net.unirfp.foodbook.modelo.dto;

import java.util.List;

import net.unirfp.foodbook.modelo.entidades.Usuario;

public record UsuarioDto(Long idUsuario, String username, String email, List<String> roles) {

	public static UsuarioDto convertA(Usuario usuario) {
		return new UsuarioDto(usuario.getIdUsuario(), usuario.getUsername(), usuario.getEmail(),
				usuario.getRoles().stream().map(rol -> rol.getNombre()).toList());
	}
}

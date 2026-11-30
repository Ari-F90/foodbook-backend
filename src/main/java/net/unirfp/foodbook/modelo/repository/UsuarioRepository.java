package net.unirfp.foodbook.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}



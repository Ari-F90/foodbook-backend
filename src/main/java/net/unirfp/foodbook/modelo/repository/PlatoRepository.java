package net.unirfp.foodbook.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Plato;

public interface PlatoRepository extends JpaRepository<Plato, Long> {

	List<Plato> findByUsuarioIdUsuario(Long idUsuario);

	List<Plato> findByEstado(String estado);

	List<Plato> findByEstadoAndNombreContainingIgnoreCase(String estado, String nombre);
	
	List<Plato> findDistinctByEstadoAndIngredientesIngredienteNombreContainingIgnoreCase(String estado, String nombre);
	
	List<Plato> findByEstadoAndUsuarioUsernameContainingIgnoreCase(String estado, String username);

}

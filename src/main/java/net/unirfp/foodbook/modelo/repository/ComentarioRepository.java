package net.unirfp.foodbook.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

	List<Comentario> findByPlatoIdPlatoOrderByFechaDesc(Long idPlato);

	boolean existsByUsuarioIdUsuarioAndPlatoIdPlato(Long idUsuario, Long idPlato);

	List<Comentario> findAllByOrderByFechaDesc();

}

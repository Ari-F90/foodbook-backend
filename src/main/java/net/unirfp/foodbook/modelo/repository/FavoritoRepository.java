package net.unirfp.foodbook.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Favorito;
import net.unirfp.foodbook.modelo.entidades.FavoritoId;

public interface FavoritoRepository extends JpaRepository<Favorito, FavoritoId> {

	List<Favorito> findByUsuarioIdUsuario(Long idUsuario);
}

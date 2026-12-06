package net.unirfp.foodbook.modelo.repository;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {

	Menu findByUsuarioIdUsuarioAndFechaInicio(Long idUsuario, LocalDate fechaInicio);
}

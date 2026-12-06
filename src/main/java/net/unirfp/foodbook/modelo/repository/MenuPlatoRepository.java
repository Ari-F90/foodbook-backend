package net.unirfp.foodbook.modelo.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.MenuPlato;
import net.unirfp.foodbook.modelo.entidades.MenuPlatoId;

public interface MenuPlatoRepository extends JpaRepository<MenuPlato, MenuPlatoId> {
}

package net.unirfp.foodbook.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Ingrediente;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long>{

}

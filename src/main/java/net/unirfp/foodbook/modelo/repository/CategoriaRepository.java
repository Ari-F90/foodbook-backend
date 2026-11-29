package net.unirfp.foodbook.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.foodbook.modelo.entidades.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

}

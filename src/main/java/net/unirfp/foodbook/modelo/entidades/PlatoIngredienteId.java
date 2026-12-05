package net.unirfp.foodbook.modelo.entidades;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatoIngredienteId implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Column(name = "ID_PLATO")
	private Long idPlato;

	@Column(name = "ID_INGREDIENTE")
	private Long idIngrediente;

}

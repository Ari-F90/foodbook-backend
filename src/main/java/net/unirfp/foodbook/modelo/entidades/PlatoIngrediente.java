package net.unirfp.foodbook.modelo.entidades;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "platoIngredienteId")
@Builder
@Entity
@Table(name = "PLATOS_INGREDIENTES")
public class PlatoIngrediente implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PlatoIngredienteId platoIngredienteId;
	
	@ManyToOne
	@MapsId("idPlato")
	@JoinColumn(name = "ID_PLATO")
	private Plato plato;

	@ManyToOne
	@MapsId("idIngrediente")
	@JoinColumn(name = "ID_INGREDIENTE")
	private Ingrediente ingrediente;

	private BigDecimal cantidad;
	
	private String unidad;
}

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
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "menuPlatoId")
@Builder
@Entity
@Table(name = "MENUS_PLATOS")
public class MenuPlato implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private MenuPlatoId menuPlatoId;
	
	@ManyToOne
	@JoinColumn(name = "ID_PLATO")
	private Plato plato;

	@ToString.Exclude
	@ManyToOne
	@MapsId("idMenu")
	@JoinColumn(name = "ID_MENU")
	private Menu menu;
}

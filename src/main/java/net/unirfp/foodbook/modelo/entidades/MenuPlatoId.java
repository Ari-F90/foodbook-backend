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
public class MenuPlatoId implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Column(name = "ID_MENU")
	private Long idMenu;

    private Integer dia;

    private String momento;
	
}

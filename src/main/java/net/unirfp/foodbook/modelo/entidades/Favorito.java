package net.unirfp.foodbook.modelo.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@EqualsAndHashCode(of = "favoritoId")
@Builder
@Entity
@Table(name = "FAVORITOS")
public class Favorito implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
	private FavoritoId favoritoId;
	
	@ManyToOne
	@MapsId("idUsuario")
	@JoinColumn(name = "ID_USUARIO")
	private Usuario usuario;

	@ManyToOne
	@MapsId("idPlato")
	@JoinColumn(name = "ID_PLATO")
	private Plato plato;

	private LocalDateTime fecha;
}

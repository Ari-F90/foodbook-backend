package net.unirfp.foodbook.modelo.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idPlato")
@Builder
@Entity
@Table(name = "PLATOS")
public class Plato implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PLATO")
	private Long idPlato;

	private String nombre;

	private String descripcion;

	@Column(name = "IMAGEN_URL")
	private String imagenUrl;

	@Column(name = "TIEMPO_PREPARACION")
	private Integer tiempoPreparacion;

	private String ingredientes;

	private String elaboracion;

	private String estado;

	@Column(name = "FECHA_CREACION")
	private LocalDateTime fechaCreacion;

	@ManyToOne
	@JoinColumn(name = "ID_USUARIO")
	private Usuario usuario;

	@ManyToOne
	@JoinColumn(name = "ID_CATEGORIA")
	private Categoria categoria;

	@ManyToOne
	@JoinColumn(name = "ID_TIPO_COCINA")
	private TipoCocina tipoCocina;

}

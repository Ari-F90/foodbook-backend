package net.unirfp.foodbook.modelo.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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

	private String elaboracion;

	private String estado;

	@Column(name = "FECHA_CREACION")
	private LocalDateTime fechaCreacion;
	
	@Builder.Default
	@ToString.Exclude
	@OneToMany(mappedBy = "plato", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<PlatoIngrediente> ingredientes = new ArrayList<>();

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

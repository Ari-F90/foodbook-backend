package net.unirfp.foodbook.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import net.unirfp.foodbook.restcontroller.CategoriaRestController;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import net.unirfp.foodbook.modelo.dto.PlatoFormDto;
import net.unirfp.foodbook.modelo.entidades.Categoria;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.entidades.TipoCocina;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.CategoriaRepository;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;
import net.unirfp.foodbook.modelo.repository.TipoCocinaRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Slf4j
@Service
public class PlatoServiceImpl implements PlatoService {

	private final CategoriaRestController categoriaRestController;
	private PlatoRepository platoRepository;
	private CategoriaRepository categoriaRepository;
	private TipoCocinaRepository tipoCocinaRepository;
	private UsuarioRepository usuarioRepository;

	public PlatoServiceImpl(PlatoRepository platoRepository, CategoriaRepository categoriaRepository,
			TipoCocinaRepository tipoCocinaRepository, UsuarioRepository usuarioRepository,
			CategoriaRestController categoriaRestController) {
		this.platoRepository = platoRepository;
		this.categoriaRepository = categoriaRepository;
		this.tipoCocinaRepository = tipoCocinaRepository;
		this.usuarioRepository = usuarioRepository;
		this.categoriaRestController = categoriaRestController;
	}

	@Override
	public List<Plato> buscarPlatos() {
		return this.platoRepository.findAll();
	}

	@Override
	public Plato buscarPlato(Long idPlato) {
		return this.platoRepository.findById(idPlato).orElse(null);
	}

	@Override
	public List<Plato> buscarPlatosPorUsuario(Long idUsuario) {
		return this.platoRepository.findByUsuarioIdUsuario(idUsuario);
	}

	@Override
	public List<Plato> buscarPlatosPublicados() {
		return this.platoRepository.findByEstado("PUBLICADO");
	}

	@Override
	public List<Plato> buscarPlatosPublicadosPorNombre(String nombre) {
		return this.platoRepository.findByEstadoAndNombreContainingIgnoreCase("PUBLICADO", nombre);
	}

	@Override
	public Plato crearPlato(PlatoFormDto platoFormDto) {

		if (!validarDatos(platoFormDto))
			return null;

		Categoria categoria = this.categoriaRepository.findById(platoFormDto.idCategoria()).orElse(null);
		TipoCocina tipoCocina = this.tipoCocinaRepository.findById(platoFormDto.idTipoCocina()).orElse(null);
		Usuario usuario = this.usuarioRepository.findById(platoFormDto.idUsuario()).orElse(null);

		if (categoria == null || tipoCocina == null || usuario == null) {
			return null;
		}

		Plato plato = Plato.builder().nombre(platoFormDto.nombre()).descripcion(platoFormDto.descripcion())
				.imagenUrl(platoFormDto.imagenUrl()).tiempoPreparacion(platoFormDto.tiempoPreparacion())
				.ingredientes(platoFormDto.ingredientes()).elaboracion(platoFormDto.elaboracion()).categoria(categoria)
				.tipoCocina(tipoCocina).usuario(usuario).estado("OCULTO").fechaCreacion(LocalDateTime.now()).build();

		try {
			return this.platoRepository.save(plato);
		} catch (Exception e) {
			log.error("No se ha podido guardar el plato: {}", e.getMessage());
			return null;
		}
	}

	@Override
	public Plato editarPlato(Long idPlato, PlatoFormDto platoFormDto) {
		Plato plato = this.platoRepository.findById(idPlato).orElse(null);
		if (!validarDatos(platoFormDto) || plato == null) {
			return null;
		}

		Categoria categoria = this.categoriaRepository.findById(platoFormDto.idCategoria()).orElse(null);
		TipoCocina tipoCocina = this.tipoCocinaRepository.findById(platoFormDto.idTipoCocina()).orElse(null);
		Usuario usuario = this.usuarioRepository.findById(platoFormDto.idUsuario()).orElse(null);

		if (categoria == null || tipoCocina == null || usuario == null
				|| !platoFormDto.idUsuario().equals(plato.getUsuario().getIdUsuario())) {
			return null;
		}

		plato.setNombre(platoFormDto.nombre());
		plato.setDescripcion(platoFormDto.descripcion());
		plato.setImagenUrl(platoFormDto.imagenUrl());
		plato.setTiempoPreparacion(platoFormDto.tiempoPreparacion());
		plato.setIngredientes(platoFormDto.ingredientes());
		plato.setElaboracion(platoFormDto.elaboracion());
		plato.setCategoria(categoria);
		plato.setTipoCocina(tipoCocina);

		try {
			return this.platoRepository.save(plato);
		} catch (Exception e) {
			log.error("No se ha podido editar el plato: {}", e.getMessage());
			return null;
		}
	}

	@Override
	public boolean borrarPlato(Long idPlato) {
		Plato plato = this.platoRepository.findById(idPlato).orElse(null);
		if (plato == null) {
			return false;
		}
		this.platoRepository.delete(plato);
		return true;
	}

	@Override
	public Plato moderarEstadoPlato(Long idPlato, String estado) {
		
		if (!"PUBLICADO".equals(estado) && !"OCULTO".equals(estado)) {
			return null;
		}
		
		Plato plato = this.platoRepository.findById(idPlato).orElse(null);
		if (plato == null) {
			return null;
		}
		plato.setEstado(estado);
		return this.platoRepository.save(plato);
	}

	private boolean validarDatos(PlatoFormDto platoFormDto) {
		if (platoFormDto.nombre() == null || platoFormDto.nombre().isBlank()) {
			return false;
		}

		if (platoFormDto.tiempoPreparacion() == null || platoFormDto.tiempoPreparacion() <= 0) {
			return false;
		}

		if (platoFormDto.ingredientes() == null || platoFormDto.ingredientes().isBlank()) {
			return false;
		}

		if (platoFormDto.elaboracion() == null || platoFormDto.elaboracion().isBlank()) {
			return false;
		}

		if (platoFormDto.idCategoria() == null || platoFormDto.idTipoCocina() == null
				|| platoFormDto.idUsuario() == null) {
			return false;
		}

		return true;
	}
}

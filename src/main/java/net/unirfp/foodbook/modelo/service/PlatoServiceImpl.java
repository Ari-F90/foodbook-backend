package net.unirfp.foodbook.modelo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import lombok.extern.slf4j.Slf4j;
import net.unirfp.foodbook.modelo.dto.IngredienteFormDto;
import net.unirfp.foodbook.modelo.dto.PlatoDto;
import net.unirfp.foodbook.modelo.dto.PlatoFormDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoDto;
import net.unirfp.foodbook.modelo.dto.QueCocinoFormDto;
import net.unirfp.foodbook.modelo.entidades.Categoria;
import net.unirfp.foodbook.modelo.entidades.Ingrediente;
import net.unirfp.foodbook.modelo.entidades.Plato;
import net.unirfp.foodbook.modelo.entidades.PlatoIngrediente;
import net.unirfp.foodbook.modelo.entidades.PlatoIngredienteId;
import net.unirfp.foodbook.modelo.entidades.TipoCocina;
import net.unirfp.foodbook.modelo.entidades.Usuario;
import net.unirfp.foodbook.modelo.repository.CategoriaRepository;
import net.unirfp.foodbook.modelo.repository.IngredienteRepository;
import net.unirfp.foodbook.modelo.repository.PlatoRepository;
import net.unirfp.foodbook.modelo.repository.TipoCocinaRepository;
import net.unirfp.foodbook.modelo.repository.UsuarioRepository;

@Slf4j
@Service
public class PlatoServiceImpl implements PlatoService {

	private PlatoRepository platoRepository;
	private CategoriaRepository categoriaRepository;
	private IngredienteRepository ingredienteRepository;
	private TipoCocinaRepository tipoCocinaRepository;
	private UsuarioRepository usuarioRepository;

	public PlatoServiceImpl(PlatoRepository platoRepository, CategoriaRepository categoriaRepository, IngredienteRepository ingredienteRepository,
			TipoCocinaRepository tipoCocinaRepository, UsuarioRepository usuarioRepository) {
		this.platoRepository = platoRepository;
		this.categoriaRepository = categoriaRepository;
		this.ingredienteRepository = ingredienteRepository;
		this.tipoCocinaRepository = tipoCocinaRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<PlatoDto> buscarPlatos() {
		return this.platoRepository.findAll().stream().map(plato -> PlatoDto.convertA(plato)).toList();
	}

	@Override
	public PlatoDto buscarPlato(Long idPlato) {
		return this.platoRepository.findById(idPlato).map(plato -> PlatoDto.convertA(plato)).orElse(null);
	}

	@Override
	public List<PlatoDto> buscarMisPlatos(Long idUsuario) {
		return this.platoRepository.findByUsuarioIdUsuario(idUsuario).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
	}

	@Override
	public List<PlatoDto> buscarPlatosPublicados() {
		return this.platoRepository.findByEstado("PUBLICADO").stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
	}

	@Override
	public List<PlatoDto> filtrarPlatosPublicadosPorNombre(String nombre) {
		return this.platoRepository.findByEstadoAndNombreContainingIgnoreCase("PUBLICADO", nombre).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
	}
	
	@Override
	public List<PlatoDto> filtrarPlatosPublicadosPorIngrediente(String nombre) {
		return this.platoRepository.findDistinctByEstadoAndIngredientesIngredienteNombreContainingIgnoreCase("PUBLICADO", nombre).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
	}
	
	@Override
	public List<PlatoDto> filtrarPlatosPublicadosPorUsuario(String nombre) {
		return this.platoRepository.findByEstadoAndUsuarioUsernameContainingIgnoreCase("PUBLICADO", nombre).stream()
				.map(plato -> PlatoDto.convertA(plato)).toList();
	}

	@Override
	@Transactional
	public PlatoDto crearPlato(PlatoFormDto platoFormDto) {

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
				.elaboracion(platoFormDto.elaboracion()).categoria(categoria)
				.tipoCocina(tipoCocina).usuario(usuario).estado("OCULTO").fechaCreacion(LocalDateTime.now()).build();

		for (IngredienteFormDto ingredienteForm : platoFormDto.ingredientes()) {
			Ingrediente ingrediente = this.ingredienteRepository.findById(ingredienteForm.idIngrediente()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el ingrediente"));
			
			PlatoIngrediente platoIngrediente = new PlatoIngrediente();
			platoIngrediente.setPlato(plato);
			platoIngrediente.setPlatoIngredienteId(new PlatoIngredienteId(plato.getIdPlato(), ingrediente.getIdIngrediente())); 
			platoIngrediente.setIngrediente(ingrediente);
			platoIngrediente.setCantidad(ingredienteForm.cantidad());
			platoIngrediente.setUnidad(ingredienteForm.unidad());
			
			plato.getIngredientes().add(platoIngrediente);
		}	
		try {
			this.platoRepository.saveAndFlush(plato);
			return PlatoDto.convertA(plato);
		} catch (Exception e) {
			log.error("No se ha podido guardar el plato: {}", e.getMessage());
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se ha podido guardar el plato");
		}
	}

	@Override
	@Transactional
	public PlatoDto editarPlato(Long idPlato, PlatoFormDto platoFormDto) {
		Plato plato = this.platoRepository.findById(idPlato).orElse(null);
		if (plato == null || !validarDatos(platoFormDto)) {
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
		
		plato.getIngredientes().clear();
		this.platoRepository.flush();
		
		for (IngredienteFormDto ingredienteForm : platoFormDto.ingredientes()) {
				Ingrediente ingrediente = this.ingredienteRepository.findById(ingredienteForm.idIngrediente()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el ingrediente"));
		
				PlatoIngrediente platoIngrediente = new PlatoIngrediente();
				platoIngrediente.setPlato(plato);
				platoIngrediente.setPlatoIngredienteId(new PlatoIngredienteId(plato.getIdPlato(), ingrediente.getIdIngrediente())); 
				platoIngrediente.setIngrediente(ingrediente);
				platoIngrediente.setCantidad(ingredienteForm.cantidad());
				platoIngrediente.setUnidad(ingredienteForm.unidad());
				
				plato.getIngredientes().add(platoIngrediente);
			}		
		
		plato.setElaboracion(platoFormDto.elaboracion());
		plato.setCategoria(categoria);
		plato.setTipoCocina(tipoCocina);

		try {
			this.platoRepository.saveAndFlush(plato);
			return PlatoDto.convertA(plato);
		} catch (Exception e) {
			log.error("No se ha podido editar el plato: {}", e.getMessage());
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se ha podido editar el plato");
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
	public PlatoDto moderarEstadoPlato(Long idPlato, String estado) {
		
		if (!"PUBLICADO".equals(estado) && !"OCULTO".equals(estado)) {
			return null;
		}
		
		Plato plato = this.platoRepository.findById(idPlato).orElse(null);
		if (plato == null) {
			return null;
		}
		plato.setEstado(estado);
		try {
			this.platoRepository.save(plato);
			return PlatoDto.convertA(plato);
		} catch (Exception e) {
			log.error("No se ha podido modificar el estado del plato: {}", e.getMessage());
			return null;
		}
	}

	private boolean validarDatos(PlatoFormDto platoFormDto) {
		if (platoFormDto.nombre() == null || platoFormDto.nombre().isBlank()) {
			return false;
		}

		if (platoFormDto.tiempoPreparacion() == null || platoFormDto.tiempoPreparacion() <= 0) {
			return false;
		}

		if (platoFormDto.ingredientes() == null || platoFormDto.ingredientes().isEmpty()) {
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
	
	@Override
	@Transactional(readOnly = true)
	public List<QueCocinoDto> queCocinoHoy(QueCocinoFormDto queCocinoFormDto){
		if (queCocinoFormDto.idsIngredientes() == null || queCocinoFormDto.idsIngredientes().isEmpty()) {
			return null;
		}
		
		List<QueCocinoDto> listaQueCocinoDto = new ArrayList<>();
		List<Plato> platosPublicados = this.platoRepository.findByEstado("PUBLICADO");
		
		for (Plato plato : platosPublicados) {
			int ingredientesTengo = 0;
			int ingredientesNecesarios = 0;
			
			List<String> ingredientesFaltan = new ArrayList<>();
			
			for (PlatoIngrediente pIngrediente: plato.getIngredientes()) {
				Ingrediente ingrediente = pIngrediente.getIngrediente();
				
				if (ingrediente.getBasico()) continue;
				ingredientesNecesarios ++;
				
				if (queCocinoFormDto.idsIngredientes().contains(ingrediente.getIdIngrediente())) {
					ingredientesTengo++;
				} else {
					ingredientesFaltan.add(ingrediente.getNombre());
				}
			}
			
			if (ingredientesTengo == 0 || ingredientesNecesarios == 0) continue;
			
			int porcentaje = ingredientesTengo * 100 / ingredientesNecesarios;
					
			listaQueCocinoDto.add(new QueCocinoDto(PlatoDto.convertA(plato), porcentaje, ingredientesFaltan));
		}
		
		listaQueCocinoDto.sort((a,b) -> b.porcentaje() - a.porcentaje());
		return listaQueCocinoDto;
	}
}

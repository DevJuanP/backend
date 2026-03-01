package com.servitec.api.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import com.servitec.api.dto.CategoriaDTO;
import com.servitec.api.dto.ProductoResponseDTO;
import com.servitec.api.model.Producto;
import com.servitec.api.repository.ProductoRepository;

@Service
public class ProductoService {

	private final ProductoRepository productoRepository;

    // 🔥 Constructor explícito para inyección
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


	public List<ProductoResponseDTO> listarProductos() {

		List<Producto> productos = productoRepository.findAll();

		return productos.stream().map(producto -> {

			ProductoResponseDTO dto = new ProductoResponseDTO();

			dto.setId(producto.getId());
			dto.setName(producto.getName());
			dto.setPrice(producto.getPrice());
			dto.setImg(producto.getImg());

			if (producto.getCaracteristicas() != null) {
	            List<String> descripciones = producto.getCaracteristicas()
	                    .stream()
	                    .map(car -> car.getDescripcion())
	                    .toList();

	            dto.setDescription(descripciones);
	        }
			
			if (producto.getSubcategoria() != null &&
		            producto.getSubcategoria().getCategoria() != null) {

		            CategoriaDTO categoriaDTO = new CategoriaDTO();

		            categoriaDTO.setName(
		                    producto.getSubcategoria()
		                            .getCategoria()
		                            .getName()
		            );

		            categoriaDTO.setSubcategoria(
		                    producto.getSubcategoria()
		                            .getName()
		            );

		            dto.setCategoria(categoriaDTO);
		        }

			return dto;

		}).collect(Collectors.toList());
	}
}
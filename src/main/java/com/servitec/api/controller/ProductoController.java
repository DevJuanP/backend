package com.servitec.api.controller;


import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.servitec.api.dto.ProductoResponseDTO;
import com.servitec.api.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin
public class ProductoController {
	
	 private final ProductoService productoService;

	    // 🔥 Inyección por constructor (igual que en el service)
	    public ProductoController(ProductoService productoService) {
	        this.productoService = productoService;
	    }

	    @GetMapping
	    public List<ProductoResponseDTO> listarProductos() {
	        return productoService.listarProductos();
	    }

}

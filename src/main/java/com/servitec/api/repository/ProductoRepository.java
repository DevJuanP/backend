package com.servitec.api.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.servitec.api.model.Producto;

import java.util.List;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>  {
	
	/*@Query("""
	           SELECT DISTINCT p FROM Producto p
	           LEFT JOIN FETCH p.subcategoria s
	           LEFT JOIN FETCH s.categoria
	           LEFT JOIN FETCH p.caracteristicas
	           """)
	    List<Producto> findAllWithRelations();
*/
	 // Trae product con subcategoria y categoria
    List<Producto> findAll();
}

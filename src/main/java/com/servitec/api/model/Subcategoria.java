package com.servitec.api.model;

import jakarta.persistence.*;

import lombok.Data;


@Entity
@Data
public class Subcategoria {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String name;

 @ManyToOne
 @JoinColumn(name = "id_categoria") // Así se llamará la FK en MySQL
 private Categoria categoria;

 public Long getId() {
	return id;
 }

 public void setId(Long id) {
	this.id = id;
 }

 public String getName() {
	return name;
 }

 public void setName(String name) {
	this.name = name;
 }

 public Categoria getCategoria() {
	return categoria;
 }

 public void setCategoria(Categoria categoria) {
	this.categoria = categoria;
 } 
 
 
}
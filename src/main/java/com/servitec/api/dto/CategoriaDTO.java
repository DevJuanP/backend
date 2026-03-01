package com.servitec.api.dto;

import lombok.Data;

@Data
public class CategoriaDTO {

    private String name;
    private String Subcategoria;
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubcategoria() {
        return Subcategoria;
    }

    public void setSubcategoria(String subcategoria) {
        this.Subcategoria = subcategoria;
    }
}
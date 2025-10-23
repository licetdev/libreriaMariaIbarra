package com.licetdev.libreriamariaibarra;

import java.util.ArrayList;

public record TipoAutor(String nombre, String nacionalidad) {

    public TipoAutor{
        System.out.println("No se encontró el autor del libro");
    }

    
}

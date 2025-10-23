package com.licetdev.libreriamariaibarra;

//ATRIBUTOS
public class Libro {
private String titulo;
private String autor;
private double precio;
private String genero;

//CONSTRUCTOR
public Libro(String titulo, String autor, double precio, String genero){
this.titulo = titulo;
this.autor = autor;
this.precio = precio;
this.genero = genero;
}

//SETTERS Y GETTERS

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    //MÉTODOS
    public void mostrarDetalleLibro(){
        System.out.println("Titulo" + getTitulo());
        System.out.println("Autor" + getAutor());
        System.out.println("Prcio" + getPrecio());
        System.out.println("Genero" + getGenero());
    }
}

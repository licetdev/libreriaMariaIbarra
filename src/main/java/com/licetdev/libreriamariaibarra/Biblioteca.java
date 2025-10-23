package com.licetdev.libreriamariaibarra;
import java.util.ArrayList;
public class Biblioteca {
    

    //MÉTODOS
    public boolean agreagrLibro(ArrayList<Libro> libros){
       if(libros != null){

        return true;
       }
       else{
         System.out.println("No se encontro el libro");
       }
       return false;
    }

    

}

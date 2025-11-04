package EjercicioFinalPOO;

import java.util.ArrayList;
import java.util.List;

public class Libreria {
    public String nombre;

    public Libreria(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    List <Categoria> lista= new ArrayList<>();

    public void AgregarCategoria (Categoria categoria){
        lista.add(categoria);
    }

    public void MostrarIventario (){
        System.out.println(nombre+":"+lista.stream().map(categoria ->(categoria)).toList());
    }




}

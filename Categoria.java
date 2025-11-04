package EjercicioFinalPOO;

import java.util.ArrayList;
import java.util.List;


public class Categoria{

    String nombre;
    List<Producto> lista = new ArrayList<>();


    public void Anadirproductos(Producto producto){
        lista.add(producto);
    }

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

public void mostrar(){
    System.out.println(nombre+" :"+lista.stream().map(producto -> producto.getNombre()+" "+producto.getPrecio()+" "+producto.getCodigo()+" "+producto.getDescripcion()+" \n").toList());
}



}

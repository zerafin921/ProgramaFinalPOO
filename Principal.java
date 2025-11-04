package EjercicioFinalPOO;

import ClasesGenericas.Caja;
import ClasesGenericas.Juguete;

public class Principal {

    public static void main(String[] args) {
ProductoRevista productorevista= new ProductoRevista("Tuya",18.5,"AJS32","Revista para jovenes");
ProductoLibro productolibro= new ProductoLibro("Don quijote",145.99,"AZDR346","Libro de aventura");
ProductoLibro productolibro2= new ProductoLibro("ballena azul",99.99,"EJV332","Libro de aventura");

Categoria categoria = new Categoria("Revistas");
Categoria categoria2 = new Categoria("Libros");

categoria.Anadirproductos(productorevista);
categoria2.Anadirproductos(productolibro);
categoria2.Anadirproductos(productolibro2);

Libreria libreria= new Libreria("ABC");
libreria.AgregarCategoria(categoria);
libreria.AgregarCategoria(categoria2);

Inventario<Libreria> inventario= new Inventario<>();
 inventario.add(libreria);

       // System.out.println(inventario.getLista().stream().map(libr->"Libreria: "+libr.getNombre()+", Categorias: "+libr.lista.stream().map(cat->cat.getNombre()).toList()).toList());
        System.out.println(inventario.getLista().stream().map(libr->"Libreria: "+libr.getNombre()+", Categorias: "+libr.lista.stream().map(cat->cat.getNombre()).toList()).toList());
        categoria.mostrar();
        categoria2.mostrar();
    }
}

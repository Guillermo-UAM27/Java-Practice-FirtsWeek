import models.Book;


public class MainBook extends Book {
    public static void main(String[] args) {

        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 863);
        Libro libro2 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 471);

        System.out.println(libro1.descripcion());
        System.out.println(libro2.descripcion());
    }

}
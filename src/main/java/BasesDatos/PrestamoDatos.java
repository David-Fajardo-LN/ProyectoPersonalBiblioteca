/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;
import java.util.ArrayList;
import java.time.LocalDate;
import ClasesLogicas.Prestamo;
import ClasesLogicas.Usuario;
import ClasesLogicas.Libro;

/**
 *
 * @author User
 */
public class PrestamoDatos {
    private ArrayList<Prestamo> prestamos;

    private PrestamoDatos() {
        prestamos = new ArrayList<>();
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;}

    public void setPrestamo(Prestamo p) {
        prestamos.add(p);}
    
    
    public static PrestamoDatos runPrestamoDatos(UsuarioDatos usuarioDatos, LibroDatos libroDatos) {
        PrestamoDatos prestamoDatos = new PrestamoDatos();
        ArrayList<Usuario> u = usuarioDatos.getUsuarios();
        ArrayList<Libro> l = libroDatos.getLibros();

        prestamoDatos.setPrestamo(new Prestamo("P001", u.get(0),  l.get(0)));
        prestamoDatos.setPrestamo(new Prestamo("P002", u.get(1),  l.get(1)));
        prestamoDatos.setPrestamo(new Prestamo("P003", u.get(2),  l.get(2)));
        prestamoDatos.setPrestamo(new Prestamo("P004", u.get(3),  l.get(3)));
        prestamoDatos.setPrestamo(new Prestamo("P005", u.get(4),  l.get(4)));
        prestamoDatos.setPrestamo(new Prestamo("P006", u.get(5),  l.get(5)));
        prestamoDatos.setPrestamo(new Prestamo("P007", u.get(6),  l.get(6)));
        prestamoDatos.setPrestamo(new Prestamo("P008", u.get(7),  l.get(7)));
        prestamoDatos.setPrestamo(new Prestamo("P009", u.get(8),  l.get(8)));
        prestamoDatos.setPrestamo(new Prestamo("P010", u.get(9),  l.get(9)));
        prestamoDatos.setPrestamo(new Prestamo("P011", u.get(10), l.get(10)));
        prestamoDatos.setPrestamo(new Prestamo("P012", u.get(11), l.get(11)));
        prestamoDatos.setPrestamo(new Prestamo("P013", u.get(12), l.get(12)));
        prestamoDatos.setPrestamo(new Prestamo("P014", u.get(13), l.get(13)));
        prestamoDatos.setPrestamo(new Prestamo("P015", u.get(14), l.get(14)));

        // Simular 5 devoluciones tardías
        ArrayList<Prestamo> p = prestamoDatos.getPrestamos();

        p.get(0).setFechaDevolucion(LocalDate.now().minusDays(5));
        p.get(0).prestamoCancelado();

        p.get(1).setFechaDevolucion(LocalDate.now().minusDays(3));
        p.get(1).prestamoCancelado();

        p.get(2).setFechaDevolucion(LocalDate.now().minusDays(7));
        p.get(2).prestamoCancelado();

        p.get(3).setFechaDevolucion(LocalDate.now().minusDays(2));
        p.get(3).prestamoCancelado();

        p.get(4).setFechaDevolucion(LocalDate.now().minusDays(10));
        p.get(4).prestamoCancelado();

        return prestamoDatos;
    }
}

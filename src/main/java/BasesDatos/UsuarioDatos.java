/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;
import java.util.ArrayList;

import ClasesLogicas.Usuario;

/**
 *
 * @author User
 */
public class UsuarioDatos {
    private ArrayList<Usuario> usuarios;

    public UsuarioDatos() {
        usuarios= new ArrayList<>();
    }

    public ArrayList getUsuarios() {
        return usuarios;}

    public void setUsuario(Usuario u) {
        usuarios.add(u);}
    
    public static UsuarioDatos runUsuariosDatos() {
        UsuarioDatos usuarioDatos = new UsuarioDatos();

        usuarioDatos.setUsuario(new Usuario("1001234567", "Carlos Mendoza",    "carlos.mendoza@gmail.com",    "0991234567"));
        usuarioDatos.setUsuario(new Usuario("1002345678", "María López",       "maria.lopez@gmail.com",       "0992345678"));
        usuarioDatos.setUsuario(new Usuario("1003456789", "Andrés Torres",     "andres.torres@gmail.com",     "0993456789"));
        usuarioDatos.setUsuario(new Usuario("1004567890", "Gabriela Ramírez",  "gabriela.ramirez@gmail.com",  "0994567890"));
        usuarioDatos.setUsuario(new Usuario("1005678901", "Diego Herrera",     "diego.herrera@gmail.com",     "0995678901"));
        usuarioDatos.setUsuario(new Usuario("1006789012", "Valentina Castro",  "valentina.castro@gmail.com",  "0996789012"));
        usuarioDatos.setUsuario(new Usuario("1007890123", "Sebastián Mora",    "sebastian.mora@gmail.com",    "0997890123"));
        usuarioDatos.setUsuario(new Usuario("1008901234", "Camila Vega",       "camila.vega@gmail.com",       "0998901234"));
        usuarioDatos.setUsuario(new Usuario("1009012345", "Juan Pacheco",      "juan.pacheco@gmail.com",      "0999012345"));
        usuarioDatos.setUsuario(new Usuario("1010123456", "Lucía Benítez",     "lucia.benitez@gmail.com",     "0990123456"));
        usuarioDatos.setUsuario(new Usuario("1011234567", "Mateo Sánchez",     "mateo.sanchez@gmail.com",     "0981234567"));
        usuarioDatos.setUsuario(new Usuario("1012345678", "Isabella Flores",   "isabella.flores@gmail.com",   "0982345678"));
        usuarioDatos.setUsuario(new Usuario("1013456789", "Alejandro Ruiz",    "alejandro.ruiz@gmail.com",    "0983456789"));
        usuarioDatos.setUsuario(new Usuario("1014567890", "Sofía Guerrero",    "sofia.guerrero@gmail.com",    "0984567890"));
        usuarioDatos.setUsuario(new Usuario("1015678901", "Daniel Vargas",     "daniel.vargas@gmail.com",     "0985678901"));

        return usuarioDatos;
    }
}

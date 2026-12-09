import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcion = "";
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        ArrayList<Instalacion> instalaciones = new ArrayList<>();
        boolean tieneUsuario = false;
        boolean existeUsuario = false;
        boolean contraseniaCorrecta = false;
        String nombre = "";
        String contrasenia = "";
        System.out.println("bienvenido a SportsCenter");
        Usuario usuarioLogueado = new Usuario("","");


        do {
            if (tieneUsuario) {
                System.out.println("Iniciar sesion");
                do {
                    System.out.println("Introduce un nombre de usuario: ");
                    nombre = sc.nextLine();

                    System.out.println("Introduce la contrasenia: ");
                    contrasenia = sc.nextLine();
                    Usuario userAux = new Usuario("","");
                    for (int i = 0;i < listaUsuarios.size();i++) {
                        userAux = listaUsuarios.get(i);
                        if (userAux.getNombre().equalsIgnoreCase(nombre)) {
                            existeUsuario = true;
                            break;
                        }
                    }

                    if (existeUsuario) {
                        if (userAux.getContrasenia().equalsIgnoreCase(contrasenia)) {
                            contraseniaCorrecta = true;
                            usuarioLogueado = userAux;
                        } else {
                            System.out.println("Contraseña o usuario incorrectos");
                        }
                    }

                }while (!existeUsuario && !contraseniaCorrecta);
                System.out.println("Bienvenido usuario " + usuarioLogueado.getNombre());
                do {
                    System.out.println("Seleccione una operacion");
                    System.out.println("1.Gestionar tus datos");
                    System.out.println("2.Gestionar reservas");
                    System.out.println("3.Añadir reservas");
                    System.out.println("4.Eliminar reservas");
                    System.out.println("5.Salir");
                    opcion = sc.nextLine();
                } while (!opcion.equalsIgnoreCase("5") || !opcion.equalsIgnoreCase("salir"));

            } else {
                do {
                    System.out.println("Seleccione una operacion a realizar (modo admin)");
                    System.out.println("1.Añadir usuario");
                    System.out.println("2.Eliminar usuario");
                    System.out.println("3.Añadir Instalacion");
                    System.out.println("4.Eliminar Instalacion (Y todas las reservas asociadas)");
                    System.out.println("5.Gestionar instalaciones");
                    System.out.println("6.Gestionar usuarios");
                    System.out.println("7.Salir");
                } while (true);
            }
        } while (true);
    }
}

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
        ArrayList<Reserva> listadeReservasUser = new ArrayList<>();
        System.out.println("bienvenido a SportsCenter");
        Usuario usuarioLogueado = new Usuario("","",listadeReservasUser);


        do {
            if (tieneUsuario) {
                System.out.println("Iniciar sesion");
                do {
                    System.out.println("Introduce un nombre de usuario: ");
                    nombre = sc.nextLine();

                    System.out.println("Introduce la contrasenia: ");
                    contrasenia = sc.nextLine();
                    Usuario userAux = new Usuario("","",listadeReservasUser);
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
                    System.out.println("Seleccione una operacion a realizar");
                    System.out.println("1.Gestionar tus datos");
                    System.out.println("2.Gestionar reservas");
                    System.out.println("3.Añadir reservas");
                    System.out.println("4.Eliminar reservas");
                    System.out.println("5.Salir");
                    opcion = sc.nextLine();
                } while (!opcion.equalsIgnoreCase("5"));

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
                    opcion = sc.nextLine();

                    if (opcion.equalsIgnoreCase("1")) {
                        System.out.println("Introduce un nombre de usuario: ");
                        String nombreAux = sc.nextLine();

                        System.out.println("Introduce una contraseña: ");
                        String contraseniaAux = sc.nextLine();

                        Usuario user = new Usuario(nombreAux,contraseniaAux,listadeReservasUser);
                        listaUsuarios.add(user);
                        tieneUsuario = true;
                    }
                    if (opcion.equalsIgnoreCase("2")) {
                        System.out.println("Introduce el usuario a eliminar");
                        String nombreAux = sc.nextLine();

                        for (int i = 0;i < listaUsuarios.size();i++) {
                            if (listaUsuarios.get(i).getNombre().equalsIgnoreCase(nombreAux)) {
                                listaUsuarios.remove(i);
                                System.out.println("Eliminado el usuario " + listaUsuarios.get(i).getNombre());
                            }
                        }

                        if (listaUsuarios.isEmpty()) {
                            tieneUsuario = false;
                        }
                    }
                } while (!opcion.equalsIgnoreCase("7"));
            }
        } while (true);
    }
}

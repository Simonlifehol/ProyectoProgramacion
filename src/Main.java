import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcion = "";
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        ArrayList<Instalacion> instalaciones = new ArrayList<>();
        boolean tieneUsuario = false;
        boolean existeUsuario = false;
        boolean contraseniaCorrecta = false;
        boolean salirPrograma = false;
        String nombre = "";
        String contrasenia = "";
        ArrayList<Reserva> listadeReservasUser = new ArrayList<>();
        boolean valido = false;
        System.out.println("bienvenido a SportsCenter");
        Usuario usuarioLogueado = new Usuario("","",listadeReservasUser);
        Usuario administrador = new Usuario("admin","admin",listadeReservasUser);
        listaUsuarios.add(administrador);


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
                    System.out.println("6.Apagar el programa");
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
                    System.out.println("8.Apagar el programa");
                    opcion = sc.nextLine();

                    if (opcion.equalsIgnoreCase("8")) {
                        salirPrograma = true;
                        break;
                    }

                    if (opcion.equalsIgnoreCase("1")) {
                        do {

                            System.out.println("Introduce un nombre de usuario: ");
                            String nombreAux = sc.nextLine();

                            System.out.println("Introduce una contraseña: ");
                            String contraseniaAux = sc.nextLine();
                            for (int i = 0; i < listaUsuarios.size(); i++) {
                                if (listaUsuarios.get(i).getNombre().equalsIgnoreCase(nombreAux)) {
                                    valido = false;
                                    System.out.println("Has introducido un usuario con nombre repetido");
                                } else {
                                    valido = true;
                                }
                            }
                            if (valido) {
                                Usuario user = new Usuario(nombreAux, contraseniaAux, listadeReservasUser);
                                listaUsuarios.add(user);
                                tieneUsuario = true;
                            }
                        } while (!valido);
                    }
                    if (opcion.equalsIgnoreCase("2")) {
                        System.out.println("Introduce el usuario a eliminar");
                        String nombreAux = sc.nextLine();

                        for (int i = 0;i < listaUsuarios.size();i++) {
                            if (listaUsuarios.get(i).getNombre().equalsIgnoreCase(nombreAux)) {
                                String nombree = listaUsuarios.get(i).getNombre();
                                listaUsuarios.remove(i);
                                System.out.println("Eliminado el usuario " + nombree);
                            }
                        }

                        if (listaUsuarios.size() <= 1) {
                            tieneUsuario = false;
                        }
                    }
                } while (!opcion.equalsIgnoreCase("7"));
            }
        } while (!salirPrograma);
    }
}

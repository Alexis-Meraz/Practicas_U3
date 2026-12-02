package music;

import java.util.Scanner;
import java.util.ArrayList;

public class Music {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Artist> lista_artistas = new ArrayList<>();

        int opc = 0;

        char otro = ' ';
        char otro_a = ' ';

        do {
            System.out.println("--------------------------");
            System.out.println("Que deseas hacer?");
            System.out.println("1- Mostrar registros de cantantes con sus cancion(es)");
            System.out.println("2- Hacer un registro de cantantes con sus cancion(es)");
            System.out.println("3- Eliminar cancion");
            System.out.println("4- Eliminar cantante");
            System.out.println("0-Salir");
            while (true) {
                if (teclado.hasNextInt()) {
                    opc = teclado.nextInt();
                    if (opc >= 0 && opc <= 4) {
                        break;
                    } else {
                        System.out.println("Entre 0 y 4");
                    }
                } else {
                    System.out.println("Solo numeros entre 0 y 4");
                    teclado.next();
                }
            }

            switch (opc) {
                case 1:
                    if (lista_artistas.isEmpty()) {
                        System.out.println("No hay registros");
                    } else {
                        for (Artist registros_artista : lista_artistas) {
                            System.out.println("-----------Artista--------------");
                            System.out.println("Nombre: " + registros_artista.name);
                            System.out.println("Edad: " + registros_artista.age);
                            System.out.println("Genero: " + registros_artista.gender);
                            System.out.println("Naciaonalidad: " + registros_artista.nationality);
                            System.out.println("Agencia: " + registros_artista.agency);
                            for (Song registros_canciones : registros_artista.songs) {
                                System.out.println("--------cancion-----------------");
                                System.out.println("Nombre: " + registros_canciones.name);
                                System.out.println("Genero: " + registros_canciones.gender);
                                System.out.println("Duracion: " + registros_canciones.duration);
                            }
                        }
                    }
                    break;
                case 2:
                    Artist registrar_artista = new Artist();
                    teclado.nextLine();
                    System.out.println("Ingresa el nombre del artista");
                    registrar_artista.name = teclado.nextLine();
                    System.out.println("Ingresa la edad del artista");
                    while (true) {
                        if (teclado.hasNextInt()) {
                            registrar_artista.age = teclado.nextInt();
                            if (registrar_artista.age >= 5 && registrar_artista.age < 84) {
                                break;
                            } else {
                                System.out.println("no tiene más de 4 años o ya esta muy ruco");
                            }
                        } else {
                            System.out.println("Ingrese solo numeros positivos");
                            teclado.next();
                        }
                    }
                    teclado.nextLine();
                    System.out.println("Escribe el genero del artista M|F|O");
                    registrar_artista.gender = teclado.next().charAt(0);
                    while (registrar_artista.gender != 'M' && registrar_artista.gender != 'F' && registrar_artista.gender != 'O') {
                        System.out.println("Dato incorrecto Escribe M o F u O");
                        registrar_artista.gender = teclado.next().charAt(0);
                    }
                    teclado.nextLine();
                    System.out.println("Ingrese la nacionalidad del artista");
                    registrar_artista.nationality = teclado.nextLine();
                    while (!registrar_artista.nationality.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")) {
                        System.out.println("Dato erroneo, escribe solo letras");
                        registrar_artista.nationality = teclado.nextLine();
                    }
                    System.out.println("Ingresa la agencia a la que pertenece el artista");
                    registrar_artista.agency = teclado.nextLine();
                    do {
                        Song registrar_cancion = new Song();
                        System.out.println("Ingresa el nombre de la cancion");
                        registrar_cancion.name = teclado.nextLine();
                        System.out.println("Ingresa el genero de la cancion");
                        registrar_cancion.gender = teclado.nextLine();
                        System.out.println("Ingresar la duracion de la cancion");
                        while (true) {
                            if (teclado.hasNextInt()) {
                                registrar_cancion.duration = teclado.nextInt();
                                if (registrar_cancion.duration >= 1 && registrar_cancion.duration < 6) {
                                    break;
                                } else {
                                    System.out.println("La cancion debe durar de entre 1 min a 5 min");
                                }
                            } else {
                                System.out.println("Unicamente ingrese numeros");
                                teclado.next();
                            }
                        }
                        teclado.nextLine();

                        registrar_artista.songs.add(registrar_cancion);

                        System.out.println("Deseas registrar otra cancion? s/n");
                        otro = teclado.next().charAt(0);
                        teclado.nextLine();
                        while (otro != 's' && otro != 'S' && otro != 'n' && otro != 'N') {
                            System.out.println("Dato invalido unicamente teclea s o n");
                            otro = teclado.next().charAt(0);
                            teclado.nextLine();
                        }
                    } while (otro == 's' || otro == 'S');
                    lista_artistas.add(registrar_artista);
                    break;
                case 3:
                    if (lista_artistas.isEmpty()) {
                        System.out.println("No se han registrado artistas");
                    } else {
                        teclado.nextLine();

                        System.out.println("Ingrese el nombre del artista");
                        String nombre_va = teclado.nextLine();

                        boolean encontro_a = false;
                        boolean encontro_c = false;

                        for (Artist registros_artista : lista_artistas) {

                            if (nombre_va.equalsIgnoreCase(registros_artista.name)) {
                                encontro_a = true;

                                System.out.println("Ingrese el nombre de la cancion que se eliminara");
                                String nombre_vc = teclado.nextLine();

                                for (int i = 0; i < registros_artista.songs.size(); i++) {

                                    if (nombre_vc.equalsIgnoreCase(registros_artista.songs.get(i).name)) {
                                        encontro_c = true;

                                        registros_artista.songs.remove(i);

                                        System.out.println("Cancion eliminada");
                                        break;
                                    }
                                }
                                if (!encontro_c) {
                                    System.out.println("No existe esa cancion");
                                }
                                break;
                            }

                        }
                        if (!encontro_a) {
                            System.out.println("No se encontro al artista");
                        }
                    }
                    break;
                case 4:
                    if (lista_artistas.isEmpty()) {
                        System.out.println("No se han registrado artistas");
                    } else {
                        teclado.nextLine();

                        System.out.println("Ingrese el nombre del artista");
                        String nombre_va = teclado.nextLine();

                        boolean encontro_a = false;

                        for (int i = 0; i < lista_artistas.size(); i++) {

                            if (nombre_va.equalsIgnoreCase(lista_artistas.get(i).name)) {
                                encontro_a = true;
                                lista_artistas.remove(i);
                                System.out.println("Se elimino al artista y sus canciones");
                                break;
                            }
                        }
                        if (!encontro_a) {
                            System.out.println("No existe ese artista");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Adios popo");
                    break;
                default: System.out.println("Dato incorrecto");
            }
        } while (opc != 0);
    }
}

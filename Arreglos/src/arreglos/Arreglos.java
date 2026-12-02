package arreglos;

import java.util.ArrayList;
import java.util.Scanner;

public class Arreglos {

    
    public static void main(String[] args) {
        ArrayList<Alumno> lista_alumno = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        int opc = 0;
        int contador_lista = -1;
        do{
            System.out.println("---------------Opciones de menu-----------");
            System.out.println("1- Mostrar elementos de la lista");
            System.out.println("2- Registrar alumno");
            System.out.println("3- Eliminar elementos de la lista (Desorganizada)");
            System.out.println("4- Eliminar Elementos de la lista (por indice)");
            System.out.println("5- Modificar datos de un elemento");
            System.out.println("6- Mostrar uniicamente un alumno");
            System.out.println("0- Salir");
            System.out.println("--------------------------");
            opc = teclado.nextInt();
            switch(opc){
                case 1: 
                    System.out.println("--------------------------------");
                    if(lista_alumno.isEmpty()){
                        System.out.println("no hay registros");
                    }
                    else{
                        for(Alumno alumno_temporal: lista_alumno){
                            if(!alumno_temporal.apellido_p.isEmpty() && !alumno_temporal.apellido_m.isEmpty()){
                             System.out.println(" |Nombre: " + alumno_temporal.nombre +" |Apellido Paterno: "+ alumno_temporal.apellido_p + " |Apellido Materno: " + alumno_temporal.apellido_m + " |Matricula: " + alumno_temporal.matriucla + " |Edad: " + alumno_temporal.edad);
                            }
                            else{
                            System.out.println("Posicion: " + lista_alumno.indexOf(alumno_temporal) + "|Nombre: " + alumno_temporal.nombre + " |Matricula: " + alumno_temporal.matriucla + " |Edad: " + alumno_temporal.edad);
                            }
                        }
                        System.out.println("Elementos en la lista: " + lista_alumno.size());        
                    }  
                break;
                case 2:
                    System.out.println("------------------------------");
                    try{
                    Alumno alumno_a_registrar = new Alumno();
                    String matricula_ingresada = "";
                    boolean matricula_repetida = false;
                    do{
                        matricula_repetida = false;
                        System.out.println("Ingrese la matricula");
                        matricula_ingresada = teclado.next();
                        while(!matricula_ingresada.matches("[0-9]+")){
                        System.out.println("Dato incorrecto ingrese solo numeros");
                        matricula_ingresada = teclado.next();
                        }
                        for (Alumno alumno_a_revisar:lista_alumno){
                           if (matricula_ingresada.equals(alumno_a_revisar.matriucla)){
                               System.out.println("Matricula previamente ingresada");
                               matricula_repetida = true;
                           }
                       }
                    }while(matricula_repetida);
                       contador_lista ++;
                       alumno_a_registrar.matriucla = matricula_ingresada; 
                       System.out.println("Ingresa el nombre del alumno");
                       alumno_a_registrar.nombre=teclado.next();
                       while(!alumno_a_registrar.nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")){
                           System.out.println("Unicamente letras");
                           alumno_a_registrar.nombre=teclado.next();
                       }
                       System.out.println("Agregar la edad del alumo");
                       while(true){
                           if(teclado.hasNextInt()){
                               alumno_a_registrar.edad = teclado.nextInt();
                               if(alumno_a_registrar.edad > 18 && alumno_a_registrar.edad <= 80){ 
                                    break;
                               }
                               else{
                                   System.out.println("No cumple con la edad adecuada");
                                 }
                           }
                           else{
                               System.out.println("Ingresa unicamente numeros");
                               teclado.next();
                           }
                       }
                       lista_alumno.add(alumno_a_registrar);
                       System.out.println("Alumno registrado correctamente");
                    }
                    catch(Exception ex){
                        System.out.println("Algun dato ingresado esta mal intentalo de nuevo");
                    }
                break;
                case 3:
                    System.out.println("Ingresar la matricula del alumno a eliminar: ");
                    String matricula = teclado.next();
                    while(!matricula.matches("[0-9]+")){
                        System.out.println("Dato incorrecto ingrese numeros");
                        matricula = teclado.next();
                    }
                    boolean encontro = false;
                    System.out.println("Antes del Foreach");
                    for(Alumno alumno_a_borrar : lista_alumno){
                        System.out.println("Dentro del Foreach");
                        if(matricula.equals(alumno_a_borrar.matriucla)){
                            encontro = true;
                            lista_alumno.remove(alumno_a_borrar);
                            System.out.println("Alumno Borrado");
                            break;
                        }
                    }
                    if(!encontro){
                        System.out.println("No se encontro el alumno");
                    }
                break;
                case 4:
                    System.out.println("Ingresar la matricula para encontrar su indice: ");
                    String matricula_i = teclado.next();
                    while(!matricula_i.matches("[0-9]+")){
                        System.out.println("Dato incorrecto ingrese numeros");
                        matricula = teclado.next();
                    }
                    boolean encontro_i = false;
                    for(int i = 0; i < lista_alumno.size(); i++){
                        System.out.println("Dentro del Foreach");
                        if(matricula_i.equals(lista_alumno.get(i).matriucla)){
                            encontro_i = true;
                                lista_alumno.remove(i);
                                System.out.println("Alumno Borrado");
                            break;
                        }
                    }
                    if(!encontro_i){
                        System.out.println("No se encontro el alumno");
                    }
                break;
                case 5:
                    System.out.println("Ingresar la matricula del alumno a modificar: ");
                    String matricula_v = teclado.next();
                    while(matricula_v.matches("[0-9]+")){
                        System.out.println("Dato invalido ingresa numeros");
                        matricula_v = teclado.next();
                    }
                    boolean encontro_m = false;
                    System.out.println("Antes del Foreach");
                    for(Alumno alumno_a_modificar : lista_alumno){
                        System.out.println("Dentro del Foreach");
                        if(matricula_v.equals(alumno_a_modificar.matriucla)){
                            encontro_m = true;
                            System.out.println("Ingrese la nueva matricula del alumno");
                            alumno_a_modificar.matriucla = teclado.next();
                            while(alumno_a_modificar.matriucla.matches("[0-9]+")){
                                System.out.println("Dato invalido ingrese un numero");
                                alumno_a_modificar.matriucla = teclado.next();
                            }
                            System.out.println("Ingresa el apellido paterno del alumno");
                            alumno_a_modificar.apellido_p = teclado.next();
                            while(alumno_a_modificar.apellido_p.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")){
                                System.out.println("Unicamente letras");
                                alumno_a_modificar.apellido_p = teclado.next();
                            }
                            System.out.println("Ingresa el apellido materno");
                            alumno_a_modificar.apellido_m = teclado.next();
                            while(alumno_a_modificar.apellido_m.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")){
                                System.out.println("Ingresar unicamente letras");
                                alumno_a_modificar.apellido_m = teclado.next();
                            }
                            System.out.println("Ingrese la nueva edad del alumno");
                            alumno_a_modificar.edad = teclado.nextInt();
                            while(true){
                                if(teclado.hasNextInt()){
                                    alumno_a_modificar.edad = teclado.nextInt();
                                    if(alumno_a_modificar.edad > 18 && alumno_a_modificar.edad <= 80){
                                        break;
                                    }
                                    else{
                                        System.out.println("No cumple con la edad adecuada");
                                    }
                                }
                                else{
                                    System.out.println("Ingresa unicamente numeros");
                                    teclado.next();
                                }
                            }
                            System.out.println("Alumno Modificado");
                            break;
                        }
                    }
                    if(!encontro_m){
                        System.out.println("No se encontro el alumno");
                    }
                break;
                case 6:
                    System.out.println("--------------------------------");
                    if(lista_alumno.isEmpty()){
                        System.out.println("no hay registros");
                    }
                    else{
                        System.out.println("Ingrese la matricula del alumno que quiera información");
                        String matricula_b = teclado.next();
                    while(matricula_b.matches("[0-9]+")){
                        System.out.println("Dato invalido ingresa numeros");
                        matricula_v = teclado.next();
                    }
                        for(int i=0; i < lista_alumno.size(); i++){
                            if(matricula_b.equals(lista_alumno.get(i).matriucla)){
                                if(!lista_alumno.get(i).apellido_p.isEmpty() && !lista_alumno.get(i).apellido_m.isEmpty())
                             System.out.println("Numero de lista: "+ i +" |Nombre: " + lista_alumno.get(i).nombre +" |Apellido Paterno: "+ lista_alumno.get(i).apellido_p + " |Apellido Materno: " + lista_alumno.get(i).apellido_m + " |Matricula: " + lista_alumno.get(i).matriucla + " |Edad: " + lista_alumno.get(i).edad);          
                            else{
                            System.out.println("Numero de lista: "+ i +" |Nombre: " + lista_alumno.get(i).nombre + " |Matricula: " + lista_alumno.get(i).matriucla + " |Edad: " + lista_alumno.get(i).edad);
                            }
                            }
                        }
                    }        
                    
                break;
                case 0:
                    System.out.println("Adios POPO");
                    break;
                default: System.out.println("Dato incorrecto");
            }
        
        }while(opc != 0);
      
    }
    
}

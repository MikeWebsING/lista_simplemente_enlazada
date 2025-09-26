/*
 * Proyecto: Implementación de Lista Simplemente Enlazada
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una Lista Simplemente Enlazada utilizando memoria dinámica.
 */
package pkg23630159_16;

import java.util.*;

public class Main {

    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);
    static Herramienta Inicio = null;

    public static Herramienta Busca(String Nombre) {
        Herramienta Posi = Inicio;
        boolean Encontrado = false;

        while ((Posi != null) && (!Encontrado)) {
            if (Posi.getNombre().equals(Nombre)) {
                Encontrado = true;
            } else {
                Posi = Posi.getSiguiente();
            }
        }
        return Posi;
    }

    public static Herramienta Ultimo() {
        Herramienta Posi, Anterior;
        Anterior = Posi = Inicio;
        while (Posi != null) {
            Anterior = Posi;
            Posi = Posi.getSiguiente();
        }
        return Anterior;
    }

    public static void Insertar(Herramienta x) {
        Herramienta Posi = new Herramienta();
        Posi = Ultimo();
        if (Posi == null) {
            Inicio = x;
        } else {
            Posi.setSiguiente(x);
        }
    }

    public static void Recorrer() {
        if (Inicio == null) {
            System.out.println("Lista Vacia");
        } else {
            Herramienta Posi = Inicio;
            System.out.println("codigo \tNombre \tExis. \tPrecio \tEspec ");
            while (Posi != null) {
                System.out.print(Posi.getCodigo() + "\t");
                System.out.print(Posi.getNombre() + "\t");
                System.out.print(Posi.getExistencia() + "\t");
                System.out.print(Posi.getPrecio() + "\t");
                System.out.println(Posi.getEspecificacion() + "\t");
                Posi = Posi.getSiguiente();
            }
        }
    }

    public static void Eliminar(String EE) {
        if (Inicio == null) {
            System.out.println("Lista Vacia");
        } else {
            Herramienta Aux, Posi, Anterior;
            boolean Encontrado = true;
            System.out.println("Ingrese el nombre que desea eliminar");
            Aux = Busca(EE = cad.nextLine());
            if (Aux == null) {
                System.out.println("No se encontro el elemento " + EE);
            } else {
                if (Aux == Inicio) {
                    Inicio = Inicio.getSiguiente();
                } else {
                    Anterior = Inicio;
                    Posi = Inicio.getSiguiente();
                    while (Encontrado) {
                        if (Posi.getNombre().equals(EE)) {
                            Encontrado = false;
                        } else {
                            Anterior = Posi;
                            Posi = Posi.getSiguiente();
                        }
                    }
                    Anterior.setSiguiente(Posi.getSiguiente());
                }
            }
            System.out.println("Elemento eliminado con exito");
        }
    }

    public static void main(String[] args) {
        String EE = null;
        int op = 0;
        while (op != 4) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Recorrer");
            System.out.println("4. Terminar");
            op = num.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Insertar");
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(num.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(cad.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(num.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(num.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(cad.nextLine());
                    Insertar(x);
                    break;
                case 2:
                    System.out.println("Eliminar");
                    Eliminar(EE);
                    break;
                case 3:
                    System.out.println("Recorrer");
                    Recorrer();
                    break;
                case 4:
                    System.out.println("Terminar");
                    break;
            }
        }
    }
}

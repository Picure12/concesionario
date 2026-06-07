package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CocheRepositorio repo = new CocheRepositorio();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- GESTIÓN DE COCHES ---");
            System.out.println("1. Listar coches");
            System.out.println("2. Insertar nuevo coche");
            System.out.println("3. Actualizar coche");
            System.out.println("4. Eliminar coche");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\nLista de coches:");
                    for (Coche c : repo.obtenerTodos()) {
                        System.out.println(c);
                    }
                    break;

                case 2:
                    System.out.print("Marca: "); String marca = sc.nextLine();
                    System.out.print("Año: "); int anio = sc.nextInt();
                    System.out.print("Color: "); sc.nextLine(); String color = sc.nextLine();
                    repo.insertar(new Coche(marca, anio, color));
                    break;

                case 3:
                    System.out.print("ID del coche a actualizar: "); int idAct = sc.nextInt();
                    System.out.print("Nueva Marca: "); sc.nextLine(); String nMarca = sc.nextLine();
                    System.out.print("Nuevo Año: "); int nAnio = sc.nextInt();
                    System.out.print("Nuevo Color: "); sc.nextLine(); String nColor = sc.nextLine();
                    repo.actualizar(idAct, new Coche(nMarca, nAnio, nColor));
                    break;

                case 4:
                    System.out.print("ID del coche a eliminar: "); int idElim = sc.nextInt();
                    repo.eliminar(idElim);
                    break;

                case 5:
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}
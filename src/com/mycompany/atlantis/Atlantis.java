package com.mycompany.atlantis;
import model.*;
import service.*;
import java.util.Scanner;

public class Atlantis {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Aldea konoha = new Aldea("Konoha");

        System.out.println("=== Registro de Misión ===");
        System.out.print("Descripción de la misión: ");
        String descripcion = sc.nextLine();

        System.out.print("Rango (D, C, B, A, S): ");
        Rango rango = Rango.valueOf(sc.nextLine().toUpperCase());

        Mission mision = new Mission(descripcion, rango);

        System.out.print("¿Cuántos ninjas agregarás? ");
        int cantidad = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        for (int i = 0; i < cantidad; i++) {

            System.out.println("Ninja #" + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Rango (Genin/Chunin): ");
            String rangoNinja = sc.nextLine();

            System.out.print("Chakra: ");
            int chakra = sc.nextInt();
            sc.nextLine();

            Ninja ninja = new Ninja(nombre, rangoNinja, chakra);
            mision.agregarNinja(ninja);
        }

        System.out.print("¿Completar misión? (s/n): ");
        String completar = sc.nextLine();

        if (completar.equalsIgnoreCase("s")) {
            mision.completarMision();
        }

        konoha.agregarMision(mision);

        System.out.println("\n=== RESULTADO FINAL ===");
         konoha.mostrarMissiones();

        sc.close();
    }
}
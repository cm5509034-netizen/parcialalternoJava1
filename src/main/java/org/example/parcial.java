package org.example;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class parcial {
    public static void main(String[] args) {

        Scanner leerTeclado = new Scanner(System.in);
        Integer opcionMenu = null;


        String GREEN = "\u001B[32m";
        String RED = "\u001B[31m";
        String YELLOW = "\u001B[33m";
        String RESET = "\u001B[0m";


        String usuarioGuardadoBaseDatos = "cristian";
        String correoGuardadoBaseDatos = "myers@gmail.com";
        String contraseñaGuardadaBaseDatos = "123";

        int intentos = 0;
        boolean autenticado = false;


        System.out.println(GREEN + "*********");
        System.out.println("GESTOR APP by CCM 2025 🤖");
        System.out.println("*********" + RESET);


        while (intentos < 3 && !autenticado) {
            System.out.print("Digita tu nombre de usuario 👤: ");
            String usuarioDigitado = leerTeclado.nextLine();
            System.out.print("Digita tu correo 📧: ");
            String correoDigitadoUsuario = leerTeclado.nextLine();
            System.out.print("Digita tu contraseña 🔑: ");
            String contraseñaDigitadaUsuario = leerTeclado.nextLine();


            if (usuarioDigitado.equals(usuarioGuardadoBaseDatos) &&
                    correoDigitadoUsuario.equals(correoGuardadoBaseDatos) &&
                    contraseñaDigitadaUsuario.equals(contraseñaGuardadaBaseDatos)) {
                autenticado = true;
                System.out.println(GREEN + "✅ Te has autenticado exitosamente!" + RESET);
            } else {
                intentos++;
                System.out.println(RED + "❌ papi no puedes entrar, llevas " + intentos + " intento(s)" + RESET);
            }
        }

        if (!autenticado) {
            System.out.println(RED + "🚫 Salite de aquí que no te has podido autenticar" + RESET);
            leerTeclado.close();
            return;
        }


        List<String> inventario = new ArrayList<>();

        System.out.println("\n******************");
        System.out.println("***** APP *****");
        System.out.println("******************");

        do {
            try {
                System.out.println("\n👕 Bienvenido a gestor de prendas...\n¿Qué quieres realizar?\n");
                System.out.println(GREEN + "1) Guardar una prenda en BD 📝" + RESET);
                System.out.println(YELLOW + "2) Mostrar el inventario de prendas 📦");
                System.out.println(RED + "3) SALIR ❌\n" + RESET);

                System.out.print("Digita una opción: ");
                opcionMenu = (Integer) leerTeclado.nextInt();


                if (opcionMenu == 1) {
                    try {
                        System.out.print("Nombre de la prenda: ");
                        String nombre = leerTeclado.nextLine();
                        leerTeclado.nextLine();

                        System.out.print("Talla (S/M/L/XL): ");
                        String talla = leerTeclado.nextLine();

                        System.out.print("Precio (entero): ");
                        int precio = Integer.parseInt(leerTeclado.nextLine().trim());

                        String prenda = nombre + " | " + talla + " | $" + precio;
                        inventario.add(prenda);

                        System.out.println(GREEN + "✅ Prenda guardada: " + prenda + RESET);
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "Precio inválido. Debe ser un número entero." + RESET);
                    }
                } else if (opcionMenu == 2) {
                    System.out.println(YELLOW + "📋 Inventario:" + RESET);
                    if (inventario.isEmpty()) {
                        System.out.println("No hay prendas registradas.");
                    } else {
                        for (String prenda : inventario) {
                            System.out.println("- " + prenda);
                        }
                    }
                } else if (opcionMenu == 3) {
                    System.out.println(RED + "👋 Saliendo del programa..." + RESET);
                    break;
                } else {
                    System.out.println(RED + "Opción no válida. Prueba con un número del 1 al 3." + RESET);
                }

                if (opcionMenu != null && opcionMenu != 3) {
                    System.out.print("\nPresiona ENTER para continuar...");

                }

            } catch (InputMismatchException ex) {
                System.out.println(RED + "Entrada inválida. Debes digitar un número (1-3)." + RESET);

                Integer Integer = (Integer) 0;
                opcionMenu = (Integer) ((Integer) -1);
                System.out.print("\nPresiona ENTER para continuar...");

            } catch (Exception ex) {
                System.out.println(RED + "Ups, algo salió mal: " + ex.getMessage() + RESET);
                System.out.print("\nPresiona ENTER para continuar...");

            }

        } while (opcionMenu == null || opcionMenu != 3);

        leerTeclado.close();
    }
}

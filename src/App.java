import models.Product;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de Personas del Listado");
        int cant = teclado.nextInt();
        teclado.nextLine();

        Product[] products = new Product[cant];

        for (int i = 0; i < cant; i++) {
            System.out.println("Ingrese Persona " + i + ": ");
            System.out.print("Nombre: ");
            String name = teclado.nextLine();

            int edad = -1;
            while (edad < 0) {
                System.out.print("  Edad: ");
                edad = teclado.nextInt();
                teclado.nextLine();

                if (edad < 0) {
                    System.out.println("  Error: La edad no debe ser negativa.");
                }
            }
            products[i] = new Product(name, edad);
        }

        BusquedaBinaria bBinaria = new BusquedaBinaria();
        bBinaria.sortByEdad(products);
        System.out.print("Valor la personada de la edad: ");
        int busqueda = teclado.nextInt();

        int res = bBinaria.findByEdad(products, busqueda);

        if (res >= 0) {
            System.out.println("La persona con la edad " + busqueda + " es " + products[res].getName());
        } else {
            System.out.println("No se encontro");
        }
        teclado.close();
    }
}

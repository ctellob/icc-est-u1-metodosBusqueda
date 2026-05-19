import models.Product;

public class BusquedaBinaria {

    public void sortByEdad(Product[] products) {
        for (int i = 0; i < products.length - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < products.length - i - 1; j++) {
                if (products[j].getedad() > products[j + 1].getedad()) {
                    Product aux = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = aux;
                    swap = true;
                }
            }
            if (!swap)
                break;
        }
    }

    public int findByEdad(Product[] products, int edadFind) {
        // Definimos bajo y alto
        int bajo = 0;
        int alto = products.length - 1;
        while (bajo <= alto) {

            for (int i = bajo; i <= alto; i++) {
                System.out.print(products[i].getedad());
                if (i < alto) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            // Definimos punto medio
            int c = (bajo + alto) / 2;
            int valorC = products[c].getedad();

            System.out.print(
                    "bajo=" + bajo + "    alto=" + alto + "    centro=" + c + "    valorCentro=" + valorC + "    --> ");

            // Comparamos con la clave
            if (valorC == edadFind) {
                System.out.println("Elemento encontrado con exito");
                return c;
            } else if (valorC < edadFind) { // SI VOY A LA DERECHA O LA IZQUIERDA
                System.out.println("Buscando a la Derecha");
                bajo = c + 1;
            } else {
                System.out.println("Buscando a la Izquierda");
                alto = c - 1;
            }
            // Si es igual, retornamos punto medio
            // Si es mayor, actualizamos el index correspondiente
            // Si es menor, actualizamos el index correspondiente
        }

        return -1;// SI no encontro la posicion
    }

}

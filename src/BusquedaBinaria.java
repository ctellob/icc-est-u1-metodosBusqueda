import models.Product;

public class BusquedaBinaria {

    public void sortByName(Product[] products) {
        for (int i = 0; i < products.length - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < products.length - i - 1; j++) {
                if (products[j].getName().compareTo(products[j + 1].getName()) > 0) {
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

    public int findByName(Product[] products, String name) {
        // Definimos bajo y alto
        int bajo = 0;
        int alto = products.length - 1;
        while (bajo <= alto) {
            // Definimos punto medio
            int c = (bajo + alto) / 2;
            // Comparamos con la clave
            if (products[c].getName().equals(name)) {
                return c;
            }
            // SI VOY A LA DERECHA O LA IZQUIERDA
            int comparacion = products[c].getName().compareTo(name);
            if (comparacion < 0) {
                bajo = c + 1;
            } else {
                alto = c - 1;
            }
            // Si es igual, retornamos punto medio
            // Si es mayor, actualizamos el index correspondiente
            // Si es menor, actualizamos el index correspondiente
        }

        return -1;// SI no encontro la posicion
    }

}

package models;

public class Product {
    // 2 atributos, Nombre y edad, Conatructor con los 2 atributos, setters,
    // getters y toString
    private String name;
    private int edad;

    public Product(String name, int edad) {
        this.name = name;
        this.edad = edad;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getedad() {
        return edad;
    }

    public void setedad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Product [name=" + name + ", edad=" + edad + "]";
    }

}

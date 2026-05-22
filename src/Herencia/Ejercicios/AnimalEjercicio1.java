package Herencia.Ejercicios;

public class AnimalEjercicio1 {
    public static void main(String[] args) {
        // Almacenar los 8 animales en un arreglo
        Animal[] animales = {
                new Animal("Jaguar", "Felino", 4),
                new Animal("Águila", "Ave", 2),
                new Animal("Tiburón", "Pez", 0),
                new Animal("Cocodrilo", "Reptil", 4),
                new Animal("Delfín", "Mamífero", 0),
                new Animal("Lobo", "Canino", 4),
                new Animal("Búho", "Ave", 2),
                new Animal("Serpiente", "Reptil", 0)
        };

        // Cabecera de la tabla
        System.out.println("---------------------------------------------");
        System.out.printf("| %-12s | %-12s | %-12s |\n", "Nombre", "Orden", "Extremidades");
        System.out.println("---------------------------------------------");

        // Un solo bucle corto para recorrer e imprimir la tabla
        for (Animal a : animales) {
            System.out.printf("| %-12s | %-12s | %-12d |\n",
                    a.getNombre(), a.getOrden(), a.getExtremidades());
        }

        System.out.println("---------------------------------------------");
    }
}

class Animal {
    private String nombre;
    private String orden;
    private int extremidades;

    public Animal(String nombre, String orden, int extremidades) {
        this.nombre = nombre;
        this.orden = orden;
        this.extremidades = extremidades;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getOrden() { return orden; }
    public void setOrden(String orden) { this.orden = orden; }

    public int getExtremidades() { return extremidades; }
    public void setExtremidades(int extremidades) { this.extremidades = extremidades; }
}

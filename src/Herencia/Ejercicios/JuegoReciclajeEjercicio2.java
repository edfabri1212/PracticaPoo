package Herencia.Ejercicios;

public class JuegoReciclajeEjercicio2 {
    public static void main(String[] args) {

        int puntajeTotal = 0;

        System.out.println("=== ¡BIENVENIDO AL JUEGO DE RECICLAJE! ===");

        // ================= NIVEL 1 =================
        System.out.println("\n--- INICIANDO NIVEL 1 ---");

        String[] q1 = {
                "1. ¿En qué contenedor se deposita el plástico y las latas?\nA) Azul\nB) Amarillo\nC) Verde",
                "2. ¿El papel y el cartón se reciclan en el contenedor azul?\nA) Verdadero\nB) Falso"
        };

        char[] a1 = {'B', 'A'};

        char[] respuestas1 = {'B', 'A'}; // respuestas simuladas

        for (int i = 0; i < q1.length; i++) {
            System.out.println("\n" + q1[i]);
            System.out.println("Tu respuesta: " + respuestas1[i]);

            if (respuestas1[i] == a1[i]) {
                System.out.println("¡Correcto! +10 puntos.");
                puntajeTotal += 10;
            } else {
                System.out.println("Incorrecto.");
            }
        }

        System.out.println("\nPuntaje acumulado en Nivel 1: " + puntajeTotal + " puntos.");

        // ================= NIVEL 2 =================
        System.out.println("\n--- INICIANDO NIVEL 2 (Preguntas de 20 pts / Error -10 pts) ---");

        String[] q2 = {
                "1. ¿Qué tipo de residuo va en el contenedor verde?\nA) Vidrio\nB) Pilas\nC) Desechos orgánicos",
                "2. ¿Cuál de estos materiales tarda más tiempo en degradarse de forma natural?\nA) Una manzana\nB) Una botella de plástico\nC) Una lata de aluminio",
                "3. ¿Las pilas y baterías se deben tirar a la basura común?\nA) Sí\nB) No, van a un punto limpio",
                "4. ¿Qué significan las 3 R de la ecología?\nA) Recoger, Reordenar, Reutilizar\nB) Reducir, Reutilizar, Reciclar\nC) Reclamar, Recibir, Reparar"
        };

        char[] a2 = {'A', 'B', 'B', 'B'};

        char[] respuestas2 = {'A', 'B', 'B', 'B'}; // respuestas simuladas

        for (int i = 0; i < q2.length; i++) {
            System.out.println("\n" + q2[i]);
            System.out.println("Tu respuesta: " + respuestas2[i]);

            if (respuestas2[i] == a2[i]) {
                System.out.println("¡Excelente! +20 puntos.");
                puntajeTotal += 20;
            } else {
                System.out.println("Incorrecto. -10 puntos.");
                puntajeTotal -= 10;
            }
        }

        // ================= FIN DEL JUEGO =================
        System.out.println("\n=============================================");
        System.out.println("            JUEGO TERMINADO                  ");
        System.out.println(" Puntaje Final Acumulado (Niveles 1 y 2): " + puntajeTotal + " pts");
        System.out.println("=============================================");
    }
}
package bloque3.tema8.ejemplos;

public class ejemplo9 {
    public static void main(String[] args) {
        for (int fila = 1; fila <= 3; fila++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("*");
            }
            System.out.println();           // salto de línea al acabar cada fila
        }
    }
}

package GIT;
import java.util.Random;

public class CineMatrices {
    private static final char LIBRE = 'L';
    private static final char OCUPADA = '0';
    private static final int FILAS = 5;
    private static final int BUTACAS = 8;
    public static void ocuparButacas(char [][] sala) {
        int ocupadas = 0;
        Random azar = new Random();
        while(ocupadas < 10) {
            int fila = azar.nextInt(sala.length);
            int butaca = azar.nextInt(sala[0].length);
            if(sala[fila][butaca] != OCUPADA) {
                sala[fila][butaca] = OCUPADA;
                ocupadas++;
            }

        }
    }
    public static void main(String [] args) {
        char [][] sala = new char[FILAS][BUTACAS];
        for (int i =1; i < 100; i++){
            System.out.println("mi compañero es gay");
        }
    }
}

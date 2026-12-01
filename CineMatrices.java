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
    public static void imprimirSala(char [][] sala) {
        System.out.print("  ");
        int sillasOcupadas = 0;
        int sillasLibres = 0;
        char [] vocales = {'A', 'E', 'I', 'O', 'U'};
        for(int i=0; i<sala[0].length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i=0; i< sala.length; i++) {
            System.out.print(vocales[i] + " ");
            for(int j=0; j<sala[0].length; j++) {
                if(sala[i][j] != OCUPADA) {
                    System.out.print(LIBRE + " ");
                    sillasLibres++;
                }
                else {
                    System.out.print(OCUPADA + " ");
                    sillasOcupadas++;
                }
            }
            System.out.println();
        }
        System.out.println("Sillas libres: " + sillasLibres + " Sillas Ocupadas: " + sillasOcupadas);
    }
    public static void main(String [] args) {
        char [][] sala = new char[FILAS][BUTACAS];
        for (int i =1; i < 100; i++){
            System.out.println("mi compañero es gay");
        }

    }
}

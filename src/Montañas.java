import java.util.Scanner;
import java.util.Random;

public class Montañas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int t = pedirTamano(sc);
        int [][] matriz = new int [t][t];

        rellenarMatriz(matriz, random);

        mostrarMatriz(matriz);

        int x;
        int y;

        do {
            System.out.println("Dime la coordenada X (fila):");
            x = sc.nextInt();

            if (x < 0 || x >= t) {
                System.out.println("Coordenada X no válida. Prueba otra vez.");
            }
        } while (x < 0 || x >= t);


        do {
            System.out.println("Dime la coordenada Y (columna):");
            y = sc.nextInt();

            if (y < 0 || y >= t) {
                System.out.println("Coordenada Y no válida. Prueba otra vez.");
            }
        } while (y < 0 || y >= t);

        System.out.println("La coordenada seleccionada es: [" + x + "][" + y + "]");

        int valor = matriz[x][y];

        System.out.println("El valor seleccionado es: " + valor);

        if (comprobarPico(matriz, x, y)){
            System.out.println("El punto es un pico");
        }else {
            System.out.println("El punto NO es un pico");
        }
        if (comprobarValle(matriz, x, y)){
            System.out.println("El punto es un valle");
        }else {
            System.out.println("El punto NO es un valle");
        }

        if (comprobarMeseta(matriz, x, y)){
            System.out.println("El punto es meseta");
        }else {
            System.out.println("El punto NO es meseta");
        }
    }
    public static int pedirTamano(Scanner sc){
        int t;

        do {
            System.out.println("Dime el tamaño de la matriz");
            t = sc.nextInt();

            if (t <= 0){
                System.out.println("Número no válido, dame uno mayor que 0");
            }
        }while (t <=0);

        return t;
    }
    public static void rellenarMatriz(int[][] matriz, Random random){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                matriz[i][j] = random.nextInt(10);
            }
        }
    }
    public static void mostrarMatriz(int[][] matriz){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static boolean comprobarPico(int[][] matriz, int x, int y) {
        boolean esPico = true;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i != x || j != y) {
                    if ( i >= 0 && i < matriz.length && j >= 0 && j < matriz.length){
                        if (matriz[i][j] > matriz[x][y]) {
                            esPico = false;
                        }
                    }
                }
            }
        }
        return esPico;
    }
    public static boolean comprobarValle(int[][] matriz, int x, int y) {
        boolean esValle = true;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i != x || j != y) {
                    if ( i >= 0 && i < matriz.length && j >= 0 && j < matriz.length){
                        if (matriz[i][j] < matriz[x][y]) {
                            esValle = false;
                        }
                    }
                }
            }
        }
        return esValle;
    }
    public static boolean comprobarMeseta(int[][] matriz, int x, int y){
        boolean esMeseta = false;
        int cantidad = 0;
        int contadorIguales = 0;
        double suma = 0;

        for (int i = x -1; i <= x + 1; i++){
            for (int j = y -1; j <= y + 1; j++){
                if (i != x || j != y){
                    if (i >= 0 && i < matriz.length && j >= 0 && j < matriz.length){
                        suma += matriz[i][j];
                        cantidad++;

                        if (i != x || j != y){
                            if (matriz[i][x] == matriz[j][y]){
                                contadorIguales++;
                            }
                        }
                    }
                }
            }
        }

        double media = (double) suma / cantidad;
        if((contadorIguales >= 3) || (suma == matriz[x][y])){
            esMeseta = true;
        }
        return esMeseta;
    }
}

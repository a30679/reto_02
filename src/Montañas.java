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
    /* pedimos un número mayor que 0 y devolvemos la matriz */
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
    /* recorremos toda la matriz con dos bucles y la rellenamos de manera aleatoria con números hasta el 9*/
    public static void rellenarMatriz(int[][] matriz, Random random){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                matriz[i][j] = random.nextInt(10);
            }
        }
    }
    /* mostramos la matriz */
    public static void mostrarMatriz(int[][] matriz){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
    /* Vemos si hay números más grandes en sus 8 vecinos */
    public static boolean comprobarPico(int[][] matriz, int x, int y) {
        //suponemos de primeras que el punto es un pico
        boolean esPico = true;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                //aquí eliminamos la opción de que se checkee a sí mismo
                if (i != x || j != y) {
                    // Comprobamos que el vecino esté dentro de la matriz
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
        //suponemos de primeras que el punto es un valle
        boolean esValle = true;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                //aquí eliminamos la opción de que se checkee a sí mismo
                if (i != x || j != y) {
                    // Comprobamos que el vecino esté dentro de la matriz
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
    public static boolean comprobarMeseta(int[][] matriz, int x, int y) {
        boolean esMeseta = false;
        int cantidad = 0;
        int contadorIguales = 0;
        double suma = 0;

        // Recorremos las posiciones que rodean a la coordenada
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                //aquí eliminamos la opción de que se checkee a sí mismo
                if (i != x || j != y) {
                    // Comprobamos que el vecino esté dentro de la matriz
                    if (i >= 0 && i < matriz.length &&
                            j >= 0 && j < matriz[i].length) {
                        suma += matriz[i][j];
                        cantidad++;
                        // Comprobamos si es igual al valor del punto que queremos comprobar
                        if (matriz[i][j] == matriz[x][y]) {
                            contadorIguales++;
                        }
                    }
                }
            }
        }
        // Calculamos la media de los vecinos
        if (cantidad > 0) {
            double media = suma / cantidad;
            // Sumamos 0.5 para poder redondear, ya que al sólo leer enteros, si sumamos 0.5. todos los decimales por
            //encima de .5, pasarán al siguiente entero.
            int mediaRedondeada = (int) (media + 0.5);

            // Comprobamos las dos condiciones de meseta
            if (mediaRedondeada == matriz[x][y] || contadorIguales >= 3) {
                esMeseta = true;
            }
        }
        return esMeseta;
    }
}

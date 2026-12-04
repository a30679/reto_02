package pokemon;

import java.util.Scanner;

public class pokemon {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        // Menu principal
        do {
            System.out.println("\n1. Mostrar debilidades");
            System.out.println("2. Mostrar tipos eficaces");
            System.out.println("3. Mostrar daño de cada tipo");
            System.out.println("4. Mostrar informacion relativa");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    verDebilidades(sc);
                    break;
                case 2:
                    verEficaces(sc);
                    break;
                case 3:
                    verDaños(sc);
                    break;
                case 4:
                    verInfo(sc);
                    break;
                case 5:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Solo puede marcar del 1 al 5");
            }
        } while (opcion != 5);
    }

    // Imprime la lista de tipos para que el usuario los vea
    public static void imprimirTipos() {
        for (int i = 0; i < Constantes.tiposPokemon.length; i++) {
            System.out.print(Constantes.tiposPokemon[i]);
        }
        System.out.println();
    }

    // Devuelve la posicion del tipo en el array, o -1 si no existe
    public static int sacarPos(String t) {
        for (int i = 0; i < Constantes.tiposPokemon.length; i++) {
            if (Constantes.tiposPokemon[i].equals(t)) {
                return i;
            }
        }
        return -1;
    }

    // Muestra que tipos son eficaces contra el pokemon (recorremos columna)
    public static void verDebilidades(Scanner sc) {
        System.out.print("Cuantos tipos tiene (1 o 2): ");
        int num = sc.nextInt();
        imprimirTipos();

        if (num == 1) {
            System.out.print("Dime el tipo: ");
            String t1 = sc.next();
            int c = sacarPos(t1);

            for (int i = 0; i < Constantes.efectividadesPokemon.length; i++) {
                if (Constantes.efectividadesPokemon[i][c] == 2) {
                    System.out.println(Constantes.tiposPokemon[i]);
                }
            }
        } else if (num == 2) {
            System.out.print("Dime el primer tipo: ");
            String t1 = sc.next();
            System.out.print("Dime el segundo tipo: ");
            String t2 = sc.next();

            int c1 = sacarPos(t1);
            int c2 = sacarPos(t2);

            // Multiplicamos el daño de ambos tipos para ver las debilidades
            for (int i = 0; i < Constantes.efectividadesPokemon.length; i++) {
                double daño = Constantes.efectividadesPokemon[i][c1] * Constantes.efectividadesPokemon[i][c2];
                if (daño > 1) {
                    System.out.println(Constantes.tiposPokemon[i] + " : x" + daño);
                }
            }
        }
    }

    // Muestra a que tipos hace x2 el atacante (recorremos fila)
    public static void verEficaces(Scanner sc) {
        imprimirTipos();
        System.out.print("Dime el tipo atacante: ");
        String t = sc.next();
        int f = sacarPos(t);

        for (int j = 0; j < Constantes.efectividadesPokemon[f].length; j++) {
            if (Constantes.efectividadesPokemon[f][j] == 2) {
                System.out.println(Constantes.tiposPokemon[j]);
            }
        }
    }

    // Recorre toda la fila del tipo atacante y dice cuanto pega a cada uno
    public static void verDaños(Scanner sc) {
        imprimirTipos();
        System.out.print("Dime el tipo atacante: ");
        String t = sc.next();
        int f = sacarPos(t);

        for (int j = 0; j < Constantes.efectividadesPokemon[f].length; j++) {
            double daño = Constantes.efectividadesPokemon[f][j];

            if (daño == 1) {
                System.out.println(Constantes.tiposPokemon[j] + " : NEUTRO");
            } else if (daño == 0) {
                System.out.println(Constantes.tiposPokemon[j] + " : NO AFECTA");
            } else if (daño == 2) {
                System.out.println(Constantes.tiposPokemon[j] + " : MUY EFICAZ");
            } else if (daño == 0.5) {
                System.out.println(Constantes.tiposPokemon[j] + " : NO MUY EFICAZ");
            }
        }
    }

    // Calcula la efectividad de un ataque concreto contra 1 o 2 tipos
    public static void verInfo(Scanner sc) {
        imprimirTipos();
        System.out.print("Dime el tipo atacante: ");
        String t1 = sc.next();
        int f = sacarPos(t1);

        System.out.print("Cuantos tipos tiene el oponente (1 o 2): ");
        int num = sc.nextInt();
        double daño = 0;

        if (num == 1) {
            System.out.print("Dime el tipo del oponente: ");
            String op1 = sc.next();
            int c = sacarPos(op1);
            daño = Constantes.efectividadesPokemon[f][c];
        } else if (num == 2) {
            System.out.print("Dime el primer tipo del oponente: ");
            String op1 = sc.next();
            System.out.print("Dime el segundo tipo del oponente: ");
            String op2 = sc.next();
            int c1 = sacarPos(op1);
            int c2 = sacarPos(op2);
            daño = Constantes.efectividadesPokemon[f][c1] * Constantes.efectividadesPokemon[f][c2];
        }

        if (daño == 2) {
            System.out.println("MUY EFICAZ");
        } else if (daño == 1) {
            System.out.println("NEUTRO");
        } else if (daño == 0) {
            System.out.println("NO AFECTA");
        } else if (daño == 0.5) {
            System.out.println("NO MUY EFICAZ");
        }
    }
}
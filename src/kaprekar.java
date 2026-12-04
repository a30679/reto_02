import java.util.Scanner;

public class kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        long cuadrado;

        do {
            System.out.println("Dame el número que quieres probar si reúne las condiciones para ser kaprekar o no: ");
            n = sc.nextInt();
            if (n != 0) {
                cuadrado = (long) Math.pow(n, 2);
                String numero = cuadrado + "";
                boolean kaprekar = false;
                for (int i = 1; i <= numero.length () -1; i++)
                {
                    //Separamos el número en dos. izquierda y derecha. Comando buscado en internet.
                    String izquierda = numero.substring(0, i);
                    String derecha = numero.substring(i);

                    // Convertimos los dos String a enteros
                    int numeroIzq = Integer.parseInt(izquierda);
                    int numeroDcha =Integer.parseInt(derecha);

                    //comprobación si kaprekar
                    if (numeroIzq + numeroDcha == n && numeroDcha != 0){
                        kaprekar = true;
                    }
                }
                if (kaprekar == false && (n!=1))
                {
                    System.out.println("NO");
                }else
                {
                    System.out.println("SI");
                }
            }
        }while (n != 0) ;
        sc.close();
    }
}

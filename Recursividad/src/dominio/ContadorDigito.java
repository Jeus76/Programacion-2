package dominio;

import java.util.Scanner;

public class ContadorDigito {

    public static void contarDigitos(int numero, int[] digitos) {

        if (numero == 0) {
            return;
        }

        int ultDigit = numero % 10;

        switch (ultDigit) {
            case 0:
                digitos[0]++;
                break;
            case 1:
                digitos[1]++;
                break;
            case 2:
                digitos[2]++;
                break;
            case 3:
                digitos[3]++;
                break;
            case 4:
                digitos[4]++;
                break;
            case 5:
                digitos[5]++;
                break;
            case 6:
                digitos[6]++;
                break;
            case 7:
                digitos[7]++;
                break;
            case 8:
                digitos[8]++;
                break;
            case 9:
                digitos[9]++;
                break;
        }


        contarDigitos(numero / 10, digitos);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce un numero (maximo de 10 digitos):  ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            int[] digitos = new int[10];

            if (numero == 0) {
                digitos[0] = 1;
            } else {
                // Trabajar con valor absoluto para números negativos
                contarDigitos(Math.abs(numero), digitos);
            }

            System.out.println("\nResultados:");
            for (int digito = 0; digito < 10; digito++) {
                if (digitos[digito] > 0) {
                    System.out.println("Digito " + digito + ": " + digitos[digito]);
                }
            }
        }
        scanner.close();
    }
}
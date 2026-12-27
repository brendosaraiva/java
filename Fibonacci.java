import java.util.Scanner;


public class Fibonacci {

    public static void fibonacci(int t){
        int av = 0;
        int nv = 1;
        int[] fibonacci = new int[t];

        for(int valor = 0; valor < t; valor++){
            System.out.print(av);
            if (valor < t - 1) {
                System.out.print(", ");
            }

            int proximo = av + nv;
            av = nv;
            nv = proximo;
        }
        System.out.print(fibonacci);
    }

    public static void main(String[] args){
        int valor = 0;
        Scanner leitura = new Scanner(System.in);
        
        System.out.print("Insira a quantidade de valores a exibir: ");
        valor = leitura.nextInt();

        fibonacci(valor);

        leitura.close();

    }

};

    
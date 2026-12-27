package poo;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;


public class Main {

    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        //Bicicleta bicicleta = new Bicicleta();

        //bicicleta.acelerar(8);

        //bicicleta.frear();

        //System.out.println("Velocidade bike: "+bicicleta.consultarVelocidade()+"km/h");

        ContaBancaria conta1 = new ContaBancaria("Amado Batista", 1000);
        ContaBancaria conta2 = new ContaBancaria("Bruna Karla", 8750);

        System.out.println("R$ "+conta1.getSaldo());
        System.out.println("R$ "+conta2.getSaldo());

        conta1.retira(200);
        conta2.retira(1000);

        System.out.println("R$ "+conta1.getSaldo());
        System.out.println("R$ "+conta2.getSaldo());

        
        System.out.println(conta2.transferencia(2000, conta1));

        System.out.println("R$ "+conta1.getSaldo());
        System.out.println("R$ "+conta2.getSaldo());

    }
}

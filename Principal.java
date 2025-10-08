package fag;

import java.util.Scanner;
import fag.objetos.Carro;

public class Principal {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Carro carroUm = new Carro();
        Carro carroDois = new Carro();

        System.out.println("Entre com o modelo do primeiro carro: ");
        carroUm.setModelo(scan.nextLine());
        System.out.println("Entre com o modelo do segundo carro: ");
        carroDois.setModelo(scan.nextLine());
        
        System.out.println("Entre com a velocidade do primeiro carro:");
        int velocidadeUm = scan.nextInt();
        carroUm.acelera(velocidadeUm);
        
        System.out.println("Entre com a velocidade do segundo carro:");
        int velocidadeDois = scan.nextInt();
        carroDois.acelera(velocidadeDois);

        System.out.println("Quanto o primeiro carro tem que frear?");
        int freiagemUm = scan.nextInt();
        carroUm.freiar(freiagemUm);

        System.out.println("Quanto o segundo carro deve frear?");
        int freiagemDois = scan.nextInt();
        carroDois.freiar(freiagemDois);

        System.out.printf("Carro um Modelo: %s  Velocidade atual: %d\n", carroUm.getModelo(), carroUm.getVelocidade());
        System.out.printf("Carro dois Modelo: %s  Velocidade atual: %d\n", carroDois.getModelo(), carroDois.getVelocidade());

        Carro vencedor = Carro.campeao(carroUm, carroDois);
          if (vencedor != null) {
            System.out.printf("O campeão é o modelo: %s com velocidade: %d\n", vencedor.getModelo(), vencedor.getVelocidade());
        } else {
            System.out.println("Empate! Ambos os carros têm a mesma velocidade.");
        }

    }
}
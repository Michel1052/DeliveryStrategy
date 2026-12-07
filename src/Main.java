import deliverymethod.Bike;
import deliverymethod.Drone;
import deliverymethod.MotorCycle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DeliveryConfirmation confirmation = new DeliveryConfirmation();

        System.out.println("Escolha o método de entrega:");
        System.out.println("1 - Bicicleta");
        System.out.println("2 - Drone");
        System.out.println("3 - Moto");
        int option = scanner.nextInt();

        switch (option) {
            case 1 -> confirmation.setDeliveryMethod(new Bike());
            case 2 -> confirmation.setDeliveryMethod(new Drone());
            case 3 -> confirmation.setDeliveryMethod(new MotorCycle());
            default -> {
                System.out.println("Opção inválida.");
                return;
            }
        }
    }
}
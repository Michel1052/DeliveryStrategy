package deliverymethod;

public class Drone implements DeliveryMethod {
    @Override
    public void select(){
        System.out.println("Método de entrega selecionado: Drone");
    }
}

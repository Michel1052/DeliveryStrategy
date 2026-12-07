package deliverymethod;

public class MotorCycle implements DeliveryMethod {
    @Override
    public void select(){
        System.out.println("Método de entrega selecionado: Moto");
    }
}

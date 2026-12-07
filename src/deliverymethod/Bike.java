package deliverymethod;

public class Bike implements DeliveryMethod{
    @Override
    public void select(){
        System.out.println("Método de entrega selecionado: Bicicleta");
    }

}

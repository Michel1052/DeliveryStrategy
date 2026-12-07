import deliverymethod.DeliveryMethod;

public class DeliveryConfirmation {

    private DeliveryMethod deliveryMethod;

    public void setDeliveryMethod(DeliveryMethod deliveryMethod) {
        if (deliveryMethod == null) {
            throw new IllegalStateException("Escolha uma forma de entrega.");
        }
        this.deliveryMethod = deliveryMethod;
        deliveryMethod.select();
    }
}

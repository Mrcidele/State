public class ShippedOrderState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi pago e enviado.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Confirmando a entrega do pedido...");
        order.setState(new DeliveredOrderState());
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível cancelar um pedido que já está em trânsito.");
    }

    @Override
    public String getNome() {
        return "Enviado";
    }
}

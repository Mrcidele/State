public class PaidOrderState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já está pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Separando e enviando o pedido...");
        order.setState(new ShippedOrderState());
    }

    @Override
    public void entregar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido ainda não foi enviado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Cancelando pedido pago. (Iniciando processo de estorno)...");
        order.setState(new CanceledOrderState());
    }

    @Override
    public String getNome() {
        return "Pago";
    }
}

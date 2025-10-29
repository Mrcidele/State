public class NewOrderState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("Processando pagamento...");
        order.setState(new PaidOrderState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível enviar um pedido que não foi pago.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível entregar um pedido que não foi pago.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Cancelando pedido novo...");
        order.setState(new CanceledOrderState());
    }

    @Override
    public String getNome() {
        return "Novo";
    }
}

public class DeliveredOrderState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi entregue.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi entregue.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi entregue.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já foi entregue. (Processo de devolução deve ser iniciado).");
    }

    @Override
    public String getNome() {
        return "Entregue";
    }
}

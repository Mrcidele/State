public class CanceledOrderState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível pagar um pedido cancelado.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível enviar um pedido cancelado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: Não é possível entregar um pedido cancelado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("AÇÃO INVÁLIDA: O pedido já está cancelado.");
    }

    @Override
    public String getNome() {
        return "Cancelado";
    }
}

# Padrão State - Sistema de Gestão de Pedidos

Implementação do padrão de projeto **State** em Java para gerenciamento do ciclo de vida de pedidos em uma loja virtual.

## Estados do Pedido

- **Novo**: Pedido criado, aguardando pagamento
- **Pago**: Pagamento confirmado, aguardando envio
- **Enviado**: Pedido despachado, em trânsito
- **Entregue**: Pedido recebido pelo cliente
- **Cancelado**: Pedido cancelado

## Estrutura do Projeto

```
State/
├── OrderState.java          # Interface dos estados
├── Order.java               # Contexto (classe principal)
├── NewOrderState.java       # Estado: Novo
├── PaidOrderState.java      # Estado: Pago
├── ShippedOrderState.java   # Estado: Enviado
├── DeliveredOrderState.java # Estado: Entregue
├── CanceledOrderState.java  # Estado: Cancelado
└── Main.java                # Testes e simulações
```

## Como Executar

### Opção 1: Script Automático
```batch
run.bat
```

### Opção 2: Manual
```bash
# Compilar
javac *.java

# Executar
java Main
```

## Fluxos de Transição

### Fluxo Completo
Novo → Pago → Enviado → Entregue

### Fluxo com Cancelamento
- Novo → Cancelado
- Pago → Cancelado

### Ações Bloqueadas
- Enviar pedido não pago
- Cancelar pedido em trânsito
- Pagar pedido cancelado

## Benefícios do Padrão State

- ✅ Elimina condicionais complexos (if/else/switch)
- ✅ Facilita adição de novos estados
- ✅ Encapsula comportamento por estado
- ✅ Código limpo e manutenível

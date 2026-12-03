package rangoja;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Simula um dia no RangoJá. Nenhuma exceção prevista derruba o programa.
 */
public class App {

    private static final Locale BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // ---- Passo 1: cardápio ----
        titulo("1. Cardápio");
        List<ItemCardapio> cardapio = new ArrayList<>();
        Prato xisSalada = new Prato("Xis Salada", 30.00, 'M');
        Bebida refri = new Bebida("Refri", 6.00, 350, false);
        Bebida chopp = new Bebida("Chopp", 12.00, 500, true);
        Sobremesa pudim = new Sobremesa("Pudim", 8.00, 150);
        cardapio.add(xisSalada);
        cardapio.add(refri);
        cardapio.add(chopp);
        cardapio.add(pudim);
        for (ItemCardapio item : cardapio) {
            System.out.println(" - " + item);
        }

        // ---- Passo 2: clientes ----
        titulo("2. Clientes");
        Cliente ana = null;
        Cliente beto = null;
        try {
            ana = new Cliente("Ana Souza", "ana@furb.br", 20);
            beto = new Cliente("Beto Lima", "beto@furb.br", 17, ana);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar clientes: " + e.getMessage());
            return; // sem clientes não há como continuar a simulação
        }
        System.out.println("Cadastrados: " + ana + " e " + beto
                + " (indicado por " + beto.getIndicadoPor().getNome() + ")");
        System.out.println("Saldo de cashback da Ana: " + dinheiro(ana.getSaldoCashback()));

        // ---- Passo 3: pedido do Beto, lendo a quantidade do teclado ----
        titulo("3. Pedido do Beto");
        Pedido pedidoBeto = new Pedido(beto);
        boolean adicionou = false;
        while (!adicionou) {
            System.out.print("Quantas unidades de \"" + xisSalada.getNome() + "\" você quer? ");
            int quantidade;
            try {
                quantidade = Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Isso não é um número inteiro. Tente de novo.");
                continue;
            } catch (NoSuchElementException e) {
                System.out.println("\nEntrada encerrada; usando quantidade 1.");
                quantidade = 1;
            }
            try {
                pedidoBeto.adicionarItem(xisSalada, quantidade);
                adicionou = true;
                System.out.println(quantidade + "x " + xisSalada.getNome() + " adicionado(s) ao pedido "
                        + pedidoBeto.getNumero() + ".");
            } catch (IllegalArgumentException e) {
                System.out.println("Quantidade inválida: " + e.getMessage());
            }
        }

        // ---- Passo 4: chopp para menor de idade ----
        titulo("4. Chopp no pedido do Beto");
        try {
            pedidoBeto.adicionarItem(chopp);
            System.out.println("Chopp adicionado.");
        } catch (IllegalArgumentException e) {
            System.out.println("Não foi possível adicionar: " + e.getMessage());
        }

        // ---- Passo 5: pedido da Ana com multi-catch ----
        titulo("5. Pedido da Ana");
        Pedido pedidoAna = new Pedido(ana);
        try {
            pedidoAna.adicionarItem(xisSalada, 2);
            pedidoAna.adicionarItem(chopp);
            pedidoAna.adicionarItem(pudim);
            pedidoAna.finalizar();
            System.out.println("Pedido " + pedidoAna.getNumero() + " finalizado. Subtotal "
                    + dinheiro(pedidoAna.calcularSubtotal()) + ", taxa "
                    + dinheiro(pedidoAna.calcularTaxaEntrega()) + ", total "
                    + dinheiro(pedidoAna.calcularValorCobrar()) + ".");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro no pedido da Ana: " + e.getMessage());
        }
        System.out.println("Tentando finalizar o mesmo pedido de novo...");
        try {
            pedidoAna.finalizar();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // ---- Passo 6: usar cashback (falha e sucesso), com finally ----
        titulo("6. Uso de cashback da Ana");
        tentarUsarCashback(ana, 100.00);
        tentarUsarCashback(ana, 5.00);

        // ---- Passo 7: cobranças ----
        titulo("7. RangoClube e Central de Cobrança");
        CentralCobranca central = new CentralCobranca();
        try {
            AssinaturaClube assinatura = new AssinaturaClube(ana, 19.90, 12);
            central.registrar(assinatura);
            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(pedidoBeto);
            pedidos.add(pedidoAna);
            for (Pedido p : pedidos) {
                if (p.isFinalizado()) {
                    central.registrar(p);
                } else {
                    System.out.println("Pedido " + p.getNumero() + " não finalizado: fora da cobrança.");
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao registrar cobranças: " + e.getMessage());
        }
        System.out.println(central.gerarRelatorio());

        teclado.close();
    }

    private static void tentarUsarCashback(Cliente cliente, double valor) {
        System.out.println(cliente.getNome() + " tenta usar " + dinheiro(valor) + " de cashback...");
        try {
            cliente.usarCashback(valor);
            System.out.println("Deu certo!");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Não deu: " + e.getMessage());
        } finally {
            System.out.println("Saldo atual: " + dinheiro(cliente.getSaldoCashback()));
        }
    }

    private static String dinheiro(double valor) {
        return String.format(BR, "R$ %.2f", valor);
    }

    private static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }
}

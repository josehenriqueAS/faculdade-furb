import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<ItemCardapio> cardapio = new ArrayList<>();

        Prato xis = new Prato("Xis Salada", 30.00, 'M');

        Bebida refri = new Bebida("Refri", 6.00, 350, false);

        Bebida chopp = new Bebida("Chopp", 12.00, 500, true);

        Sobremesa pudim = new Sobremesa("Pudim", 8.00, 150);
        
        cardapio.add(xis); cardapio.add(refri); cardapio.add(chopp); cardapio.add(pudim);

        System.out.println("=== Cardápio ==="); for (ItemCardapio item : cardapio) System.out.println(item);

        Cliente ana = new Cliente("Ana", "ana@furb.br", 20);

        Cliente beto = new Cliente("Beto", "beto@furb.br", 17, ana);

        System.out.printf("Cashback da Ana após indicação: R$ %.2f%n", ana.getSaldoCashback());

        Pedido pedidoBeto = new Pedido(beto);
        int quantidade;

        while (true) {
            System.out.print("Quantos Xis Salada deseja pedir para Beto? ");
            try { quantidade = Integer.parseInt(scanner.nextLine().trim()); if (quantidade < 1) throw new IllegalArgumentException("Digite uma quantidade maior que zero.");
                 break; 
                } 
            catch (IllegalArgumentException e) { System.out.println("Quantidade inválida. Digite um número inteiro maior que zero.");
                }
        }
        try{ pedidoBeto.adicionarItem(xis, quantidade); System.out.println("Itens adicionados ao pedido do Beto."); 

            }
            catch (IllegalArgumentException e) { System.out.println("Não foi possível adicionar: " + e.getMessage()); 

            }

        try{ pedidoBeto.adicionarItem(chopp); 

        }
            catch (IllegalArgumentException e) { System.out.println("Chopp não adicionado: " + e.getMessage()); 

            }

        Pedido pedidoAna = new Pedido(ana);

        try{ pedidoAna.adicionarItem(xis); pedidoAna.adicionarItem(refri); pedidoAna.adicionarItem(pudim); pedidoAna.finalizar(); System.out.println("Pedido da Ana finalizado."); 
        }

            catch (IllegalArgumentException | IllegalStateException e) { System.out.println("Erro no pedido da Ana: " + e.getMessage()); 
            }

        try{ pedidoAna.finalizar(); 
        }

            catch (IllegalStateException e) { System.out.println("Segunda finalização: " + e.getMessage()); 

            }

        try{ ana.usarCashback(ana.getSaldoCashback() + 100); 

        } 
            catch (SaldoInsuficienteException e) { System.out.println(e.getMessage()); 

            }
        finally { System.out.printf("Saldo atual da Ana: R$ %.2f%n", ana.getSaldoCashback()); }

        AssinaturaClube assinatura = new AssinaturaClube(ana, 19.90, 12);

        CentralCobranca central = new CentralCobranca(); central.registrar(assinatura); central.registrar(pedidoAna);

        // Só pedidos finalizados entram na central de cobrança.
        System.out.println("=== Relatório de cobranças ==="); System.out.println(central.gerarRelatorio());
        scanner.close();
    }
}


package src.menu;

import java.util.Scanner;
import java.time.format.DateTimeFormatter;

import src.produto.Catalogo;
import src.produto.Produto;
import src.cliente.CadastroCliente;
import src.estoque.Estoque;
import src.vendedor.CadastroVendedor;
import src.venda.Venda;
import src.venda.ItemCarrinho;

public class MenuRelatorio {

    private Catalogo catalogo;
    private Estoque estoque;
    private CadastroCliente cadastroCliente;
    private CadastroVendedor cadastroVendedor;
    private Scanner entrada;
    private MenuVenda menuVenda;

    public MenuRelatorio(Catalogo catalogo, Estoque estoque, CadastroCliente cadastroCliente, CadastroVendedor cadastroVendedor, Scanner entrada, MenuVenda menuVenda) {
        this.catalogo = catalogo;
        this.estoque = estoque;
        this.cadastroCliente = cadastroCliente;
        this.cadastroVendedor = cadastroVendedor;
        this.entrada = entrada;
        this.menuVenda = menuVenda;
    }

    public void executar() {

        int opcaoRelatorio = -1;

        while (opcaoRelatorio != 0) {
            System.out.println("\n----- MENU DE RELATÓRIOS -----\n");
            System.out.println(" 1 - Relatório de produtos");
            System.out.println(" 2 - Relatório de estoque");
            System.out.println(" 3 - Relatório de clientes");
            System.out.println(" 4 - Relatório de vendedores");
            System.out.println(" 5 - Relatório da última venda");
            System.out.println(" 0 - Voltar\n");
            System.out.print("Escolha uma opção: ");

            opcaoRelatorio = entrada.nextInt();
            System.out.println("------------------------------");

            if (opcaoRelatorio == 1) {

                System.out.println("\n----- RELATÓRIO DE PRODUTOS -----\n");
                catalogo.listarProdutos();

            } else if (opcaoRelatorio == 2) {

                System.out.println("\n----- RELATÓRIO DE ESTOQUE -----");

                for (Produto produto : catalogo.getProdutos().values()) {

                    int quantidade = estoque.consultarEstoque(produto.getCodigo());

                    System.out.println("Produto: " + produto.getNome());
                    System.out.println("Quantidade em estoque: " + quantidade);
                }

            } else if (opcaoRelatorio == 3) {

                System.out.println("\n----- RELATÓRIO DE CLIENTES -----\n");
                cadastroCliente.listarClientes();

            } else if (opcaoRelatorio == 4) {

                System.out.println("\n----- RELATÓRIO DE VENDEDORES -----\n");
                cadastroVendedor.listarVendedores();

            } else if (opcaoRelatorio == 5) {

                exibirUltimaVenda();

            } else if (opcaoRelatorio == 0) {

                System.out.println("Voltando ao menu principal...");

            } else {

                System.out.println("Opção inválida!");
            }
        }
    }


    private void exibirUltimaVenda() {

        Venda venda = menuVenda.getUltimaVenda();

        if (venda == null) {
            System.out.println("\nNenhuma venda foi realizada ainda.");
            return;
        }

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("\n----- RELATÓRIO DA ÚLTIMA VENDA -----\n");
        System.out.println("Data: " + venda.getDataHora().format(formato));
        System.out.println("Cliente: " + venda.getCliente().getNome());
        System.out.println("Vendedor: " + venda.getVendedor().getNome());

        System.out.println("------------------------------------");
        System.out.printf("%-18s %3s %8s %8s%n",
                "Produto", "Qtd", "Unit.", "Subt.");

        for (ItemCarrinho item : venda.getItens()) {
            System.out.printf("%-18s %3d %8.2f %8.2f%n",
                    item.getProduto().getNome(),
                    item.getQuantidade(),
                    item.getProduto().getPreco(),
                    item.calcularSubtotal());
        }

        System.out.println("------------------------------------");
        System.out.printf("Subtotal:                 R$ %8.2f%n",
                venda.getSubtotal());

        System.out.printf("Imposto (25%%):            R$ %8.2f%n",
                venda.getImposto());

        System.out.printf("Comissão (5%%):            R$ %8.2f%n",
                venda.getComissao());

        System.out.println("------------------------------------");
        System.out.printf("TOTAL A PAGAR:             R$ %8.2f%n",
                venda.getTotal());

        System.out.println("------------------------------------");
    }
}

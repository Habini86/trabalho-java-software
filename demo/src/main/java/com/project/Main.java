package com.project;

import java.util.Scanner;

public final class Main {
    // Construtor privado para evitar instanciamento
    private Main() {
    }

    public static void main(String[] args) {
        MaquinaRefrigerante maquina = new MaquinaRefrigerante();
        Scanner sc = new Scanner(System.in);
        inicializarProdutos(maquina);
        inicializarDinheiro(maquina);
        executarMenuPrincipal(maquina, sc);
        sc.close();
    }

    private static void inicializarProdutos(MaquinaRefrigerante maquina) {
        maquina.adicionarProduto(new Produto(0, "Coca-Cola", 5.0, 10));
        maquina.adicionarProduto(new Produto(0, "Fanta", 4.5, 8));
        maquina.adicionarProduto(new Produto(0, "Sprite", 4.0, 7));
        maquina.adicionarProduto(new Produto(0, "Pepsi", 4.8, 6));
        maquina.adicionarProduto(new Produto(0, "Guaraná", 3.5, 12));
    }

    private static void inicializarDinheiro(MaquinaRefrigerante maquina) {
        maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_050, 10);
        maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_1, 10);
        maquina.adicionarDinheiroInterno(Dinheiro.CEDULA_2, 10);
        maquina.adicionarDinheiroInterno(Dinheiro.CEDULA_5, 10);
        maquina.adicionarDinheiroInterno(Dinheiro.CEDULA_10, 10);
    }

    private static void executarMenuPrincipal(MaquinaRefrigerante maquina, Scanner sc) {
        while (true) {
            System.out.println();
            System.out.println("1- Comprar | 2- Menu da Máquina | 0- Sair");
            int op = sc.nextInt();
            sc.nextLine();
            if (op == 0)
                break;
            if (op == 1) {
                realizarCompra(maquina, sc);
            } else if (op == 2) {
                executarMenuMaquina(maquina, sc);
            }
        }
    }

    private static void realizarCompra(MaquinaRefrigerante maquina, Scanner sc) {
        System.out.println();
        System.out.println("Produtos disponíveis:");
        for (Produto p : maquina.getProdutos().values()) {
            System.out.println("ID: " + p.getId() + " | Produto: " + p.getNome() + ", Preço: R$" + p.getPreco()
                    + ", Quantidade: " + p.getQuantidade());
        }
        System.out.println();
        System.out.print("Escolha o ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();
        Produto escolhido = maquina.getProdutos().get(id);
        if (escolhido == null || escolhido.getQuantidade() <= 0) {
            System.out.println("Produto inválido ou sem estoque.");
            return;
        }
        double valorFaltante = escolhido.getPreco();
        System.out.println();
        System.out.println("Preço do produto: R$" + escolhido.getPreco());
        while (valorFaltante > 0) {
            valorFaltante = inserirDinheiro(maquina, sc, valorFaltante);
        }
        boolean sucesso = maquina.efetuarCompra(id);
        System.out.println();
        if (sucesso) {
            Venda venda = maquina.getVendas().get(maquina.getVendas().size() - 1);
            if (venda.getTroco() > 0) {
                System.out.println("Compra realizada com sucesso! Seu troco: R$"
                        + String.format("%.2f", venda.getTroco()));
            } else {
                System.out.println("Compra realizada com sucesso!");
            }
        } else {
            System.out.println("Erro ao realizar compra.");
        }
    }

    private static double inserirDinheiro(MaquinaRefrigerante maquina, Scanner sc, double valorFaltante) {
        System.out.println();
        System.out.println("Falta inserir: R$" + String.format("%.2f", valorFaltante));
        System.out.print("Insira UMA unidade de dinheiro (MOEDA_050, MOEDA_1, CEDULA_2, CEDULA_5, \nCEDULA_10): ");
        String tipo = sc.next();
        Dinheiro dinheiro = Dinheiro.valueOf(tipo);
        maquina.inserirDinheiroCliente(dinheiro, 1);
        double inserido = dinheiro.getValor();
        valorFaltante -= inserido;
        sc.nextLine();
        return valorFaltante;
    }

    private static void executarMenuMaquina(MaquinaRefrigerante maquina, Scanner sc) {
        while (true) {
            System.out.println();
            System.out.println("--- Menu da Máquina ---");
            System.out.println(
                    "1- Adicionar Produto | 2- Adicionar Dinheiro | 3- Relatório Vendas | \n4- Relatório Produtos | 5- Relatório Dinheiro | 0- Voltar");
            int mop = sc.nextInt();
            sc.nextLine();
            if (mop == 0)
                break;
            switch (mop) {
                case 1:
                    adicionarProdutoMenu(maquina, sc);
                    break;
                case 2:
                    adicionarDinheiroMenu(maquina, sc);
                    break;
                case 3:
                    System.out.println();
                    MaquinaRelatorio.relatorioVendas(maquina);
                    break;
                case 4:
                    System.out.println();
                    MaquinaRelatorio.relatorioProdutos(maquina);
                    break;
                case 5:
                    System.out.println();
                    MaquinaRelatorio.relatorioDinheiroInterno(maquina);
                    break;
            }
        }
    }

    private static void adicionarProdutoMenu(MaquinaRefrigerante maquina, Scanner sc) {
        System.out.println();
        System.out.print("Nome: ");
        String n = sc.nextLine();
        System.out.print("Preço: ");
        double p = sc.nextDouble();
        System.out.print("Qtd: ");
        int q = sc.nextInt();
        maquina.adicionarProduto(new Produto(0, n, p, q));
        sc.nextLine();
    }

    private static void adicionarDinheiroMenu(MaquinaRefrigerante maquina, Scanner sc) {
        System.out.println();
        System.out.print("Tipo (MOEDA_050, MOEDA_1, CEDULA_2, CEDULA_5, CEDULA_10): ");
        String t = sc.next();
        System.out.print("Qtd: ");
        int qt = sc.nextInt();
        maquina.adicionarDinheiroInterno(Dinheiro.valueOf(t), qt);
        sc.nextLine();
    }
}
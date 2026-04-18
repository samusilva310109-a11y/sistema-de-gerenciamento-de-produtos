package br.com.samuel.main;

import br.com.samuel.main.model.Produto;
import br.com.samuel.main.repository.ProdutosRepository;

import java.util.Scanner;

public class Interface extends ProdutosRepository{



    public void exibirInterface(){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o código do produto: ");
        int codProduto = input.nextInt();

        input.nextLine();

        System.out.println("Digite a descricao do produto: ");
        String descricao = input.nextLine();

        System.out.println("Digite a marca do produto: ");
        String marca = input.nextLine();

        System.out.println("Digite o nome do produto: ");
        String nomeProduto = input.nextLine();

        System.out.println("Digite a quantidade do produto: ");
        int qtdeProduto = input.nextInt();

        System.out.println("Digite o preço do produto: ");
        double precoProduto = input.nextDouble();

        Produto produto = new Produto(codProduto, descricao, marca, nomeProduto, qtdeProduto, precoProduto);

        adicionarProdutos(produto);
        exibirProdutos();
    }



}

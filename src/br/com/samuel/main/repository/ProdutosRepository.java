package br.com.samuel.main.repository;

import br.com.samuel.main.model.Produto;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ProdutosRepository {

    private final Map<AtomicInteger, Produto> produtos = new HashMap<AtomicInteger, Produto>();
    private AtomicInteger id = new AtomicInteger(1);

    public void adicionarProdutos(Produto produto) {
        produtos.put(id, produto);
    }

    public void exibirProdutos() {
        produtos.forEach((codigo, produto) -> {
            System.out.println(codigo + " - " + produto);
        });
    }
}

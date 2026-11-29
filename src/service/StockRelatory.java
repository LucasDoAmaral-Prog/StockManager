package src.service;


import src.model.Moviments;
import src.model.Product;

import java.util.*;

public class StockRelatory {

    private final ServiceStock serviceStock;

    public StockRelatory(ServiceStock serviceStock) {

        this.serviceStock = serviceStock;

    }

    public Double calculateTotalValue(){

        return this.serviceStock.findAllProducts().stream().mapToDouble(Product::getPrice).average().orElse(0.0);


    }

    public double calculateTotalQuantity(){

        return this.serviceStock.findAllProducts().stream().mapToDouble(Product::getQuantity).sum();

    }

    public double calculateAveragePrice(){

        return this.serviceStock.findAllProducts().stream().mapToDouble(product -> product.getPrice() * product.getQuantity()).average().orElse(0);

    }

    public List<Product> findProductsBelowStock(int quantity){

        return this.serviceStock.findAllProducts()
                .stream()
                .filter(product -> product.getQuantity() < quantity)
                .toList();

    }

    public Product findMostExpensiveProduct() {


        return this.serviceStock.findAllProducts()
                .stream()
                .max(Comparator.comparingDouble(Product::getPrice))
                .orElse(null);

    }
}
//A. Gerenciamento de produtos
//Prioridade alta
//- removeProduct(int id): remover produto.
//        - updateProduct(int id, ...): atualizar informações.
//        - findProductByName(String name): buscar por nome.
//- findProductsByName(String name): pesquisar por parte do nome.
//
//B. Relatórios de estoque
//Prioridade alta
//- calculateTotalValue(): calcular o valor financeiro total do estoque.
//- calculateTotalQuantity(): somar todas as unidades.
//        - findProductsBelowStock(int quantity): encontrar produtos com estoque baixo.
//- findMostExpensiveProduct(): encontrar o produto mais caro.
//
//C. Histórico de movimentações
//Prioridade média
//- findMovementsByProduct(int id): consultar movimentações de determinado produto.
//- findLastMovement(): consultar a movimentação mais recente.
//- countMovements(): contar movimentações realizadas.
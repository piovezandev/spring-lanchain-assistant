package br.com.piovezandev.springlangchainassistant.utils;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AssistantTools {

 private static final Map<String, Integer> STOCK = Map.of(
         "notebook", 15,
         "mouse", 50,
         "teclado", 30,
         "monitor", 8
 );

 @Tool("Verifica a disponibilidade em estoque de um produto especifico.")
 public String checkStock(String product){
     Integer quantity = STOCK.get(product.toLowerCase());
     if(quantity == null){
         return "Produto não encontrado no catalogo";
     }
     return String.format("Produto: %s - Estoque:%d unidade", product, quantity);
 }


    @Tool("Calcula o valor total da compra com base no produto e quantidade")
    public String calculatePurchase(String product, Integer quantity){

      Map<String, Double> prices = Map.of(
                "notebook", 3500.0,
                "mouse", 80.0,
                "teclado", 250.0,
                "monitor", 1200.0
        );

      Double price = prices.get(product.toLowerCase());

      if(price == null){
          return "Produto não encontrado.";
      }

      double total = price * quantity;
      double discount = quantity >= 5 ? 0.10 : 0.0;
      double finalPrice = total * (1 - discount);

      return String.format("%s x%d - R$ %.2f (desconto: %.0f%%)", product, quantity, finalPrice, discount * 100);
    }

}

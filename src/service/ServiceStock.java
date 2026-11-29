package src.service;

import src.model.Moviments;
import src.model.Product;

import java.util.*;

public class ServiceStock{

    private final Map<Integer, Product> products = new HashMap<>();
    private final Set<String> productNames = new HashSet<>();
    private final LinkedList<Moviments> moviments = new LinkedList<>();


    public void addMoviments(Moviments moviments){
        this.moviments.addFirst(moviments);
    }


    public boolean remove(int id){

        Product removed = products.remove(id);

        if(removed == null) return false;

        this.refreshProductsName();

        return true;
    }

    public boolean add(Product product){

        if(this.products.containsKey(product.getId())) return false;

        this.products.put(product.getId(), product);

        this.refreshProductsName();

        return true;

    }

    public Product findId(int id){

        return this.products.get(id);

    }

    public Product findName(String name){

        return this.products.values().stream().filter(product -> product.getName().equals(name)).findFirst().orElse(null);

    }

    public List<Product> findNames(String name){

        return this.products.values().stream().filter(product -> product.getName().toLowerCase().contains(name.toLowerCase())).toList();

    }
    public void refreshProductsName(){

        productNames.clear();

        products.values().forEach(product -> productNames.add(product.getName()));

    }

    public boolean addStock(int id,  int quantity){

        Product recoveryId = this.findId(id);

        if(quantity > 0 && recoveryId != null)  {
            recoveryId.setQuantity(recoveryId.getQuantity() + quantity);
            this.addMoviments(
                    new  Moviments(recoveryId.getId(), recoveryId.getName(), "ENTRY",quantity)
            );

            return true;
        }

        return false;

    }

    public boolean removeStock(int id, int quantity){

        Product product = this.findId(id);

        if(quantity > 0 && product != null && product.getQuantity() >= quantity)  {

            product.setQuantity(product.getQuantity() - quantity);
            this.addMoviments(
                    new Moviments(product.getId(), product.getName(), "EXIT", quantity)
            );

            return true;
        }

        return false;

    }


    public List<Moviments> findAllMoviments(){

        return new ArrayList<>(moviments);

    }

    public List<Product> findAllProducts(){
        return new ArrayList<>(products.values());
    }

    public List<String> findAllNames(){

        return new ArrayList<>(productNames);

    }

}
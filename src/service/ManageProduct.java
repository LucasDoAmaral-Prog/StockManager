package src.service;


import src.model.Moviments;
import src.model.Product;

import java.util.*;


public class ManageProduct {

   private final ServiceStock serviceStock;


    public ManageProduct(ServiceStock serviceStock) {

        this.serviceStock = serviceStock;

    }

    public boolean addProduct(Product product){

        return this.serviceStock.add(product);

    }

    public boolean removeProduct(int id){

        Product product = this.serviceStock.findId(id);

        if(product != null && product.getQuantity() != 0) return false;

        return this.serviceStock.remove(id);



    }

    public boolean updateProduct(int id, String name, double price){
        Product product = this.serviceStock.findId(id);

        if(product != null) {


            String nameProduct = name.isBlank() ? product.getName() : name;
            product.setName(nameProduct);
            product.setPrice(price);

            this.serviceStock.refreshProductsName();

            return true;
        }

        return false;
    }

    public Product findProductByName(String name){

        return this.serviceStock.findName(name);

    }

    public List<Product> findProductByNames(String name){

        return this.serviceStock.findNames(name);

    }





}

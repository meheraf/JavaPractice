package InventorySystem;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    List<Product> products = new ArrayList<>();

    public List<Product> getProducts() {
        return products;
    }
    

    public void addProduct(Product product){
        if (product == null) {
            throw new IllegalArgumentException("Product info cannot be empty");
        }
        boolean productExist = products.stream()
                    .anyMatch(e -> e.getProductId()==product.getProductId());
        if(productExist){
            throw new IllegalArgumentException("Product "+product.getProductId()+" already exist");
        }
        products.add(product);
    }

    public Product findProduct(int id){
        return products.stream()
                .filter(p -> p.getProductId()==id)
                .findFirst()
                .orElseThrow(()-> new IllegalArgumentException("No product with Id: " +id));
    }

    public void purchaseProduct(int id, int quantity){
        Product product = findProduct(id);
        if (product.getStockQuantity()<quantity) {
            throw new IllegalArgumentException("Quantity "+quantity+ " is not available for the product: "+id);
        }
        
        product.setStockQuantity(product.getStockQuantity()-quantity);

    }
    public void restockProduct(int id, int quantity){
        Product product = findProduct(id);
        
        product.setStockQuantity(product.getStockQuantity()+quantity);

    }




}

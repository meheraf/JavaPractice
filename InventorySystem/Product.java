package InventorySystem;


public abstract class Product {

    private int productId; 
    private String name;
    private int price;
    private int stockQuantity;
    
    public Product(int productId, String name, int price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    

    @Override
    public String toString(){
        return String.format("Product Id: %d, Product Name: %s, Price: %d, Available Quantity: %d", productId, name, price, stockQuantity);
    }

}

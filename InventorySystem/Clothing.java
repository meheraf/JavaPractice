package InventorySystem;

public class Clothing extends Product {

    private String size;

    public Clothing(int productId, String name, int price, int stockQuantity, String size) {
        super(productId, name, price, stockQuantity);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String toString(){
        return String.format("Clothing | %s, Size: %s", super.toString(), size);
    }


}

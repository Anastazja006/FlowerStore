package model;

public class FlowerProduct extends Product {

    public FlowerProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double getCalculatedPrice(boolean isDelivery) {
        return getPrice();
    }

    @Override
    public String getReceiptLabel() {
        return "[FLOWER ]";
    }
}
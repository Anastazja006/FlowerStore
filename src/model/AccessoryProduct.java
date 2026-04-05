package model;

public class AccessoryProduct extends Product {

    public AccessoryProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double getCalculatedPrice(boolean isDelivery) {
        if (isDelivery) {
            return getPrice() * 0.95;
        }
        return getPrice();
    }

    @Override
    public String getReceiptLabel() {
        return "[ACCESS ]";
    }
}
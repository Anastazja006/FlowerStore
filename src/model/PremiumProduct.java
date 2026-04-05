package model;

public class PremiumProduct extends Product {

    public PremiumProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double getCalculatedPrice(boolean isDelivery) {
        return getPrice() * 1.25;
    }

    @Override
    public String getReceiptLabel() {
        return "[PREMIUM]";
    }
}
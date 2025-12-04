package ua.model;

public class Property {
    private String address;
    private double price;
    private double area;

    public Property(String address, double price, double area) {
        this.address = address;
        this.price = price;
        this.area = area;
    }

    public String getAddress() { return address; }
    public double getPrice() { return price; }
    public double getArea() { return area; }

    // Метод, щоб зручно перетворювати об'єкт у рядок таблиці
    public Object[] toRow() {
        return new Object[]{address, price, area};
    }
}
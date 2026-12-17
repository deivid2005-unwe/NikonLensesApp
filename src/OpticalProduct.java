public abstract class OpticalProduct {
    private final int id;
    private String model;
    private double price;
    private int qty;

    protected OpticalProduct(int id, String model, double price, int qty) {
        this.id = id;
        this.model = model;
        this.price = price;
        this.qty = qty;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public abstract String getAvailabilityStatus();
}
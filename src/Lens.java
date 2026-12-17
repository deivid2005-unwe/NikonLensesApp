public class Lens extends OpticalProduct {
    private String mount;
    private String lensType;
    private String status;

    public Lens(int id, String model, String mount, String lensType, double price, int qty) {
        super(id, model, price, qty);
        this.mount = mount;
        this.lensType = lensType;
        this.status = (qty == 0) ? "Изчерпан" : "В наличност";
    }

    public Lens(int id, String model, String mount, String lensType, double price, int qty, String status) {
        super(id, model, price, qty);
        this.mount = mount;
        this.lensType = lensType;
        this.status = status;
    }

    public String getMount() {
        return mount;
    }

    public void setMount(String mount) {
        this.mount = mount;
    }

    public String getLensType() {
        return lensType;
    }

    public void setLensType(String lensType) {
        this.lensType = lensType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getAvailabilityStatus() {
        return getQty() == 0 ? "Изчерпан" : "В наличност";
    }
}
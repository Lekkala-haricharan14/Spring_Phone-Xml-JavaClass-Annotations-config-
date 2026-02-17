package phoneannotations;

public class PhoneEntity {
    private int id;
    private String name;
    private String model;
    private String brand;
    private double cost;
    private int cameraMP;
    private String dor;

    public PhoneEntity() {
    }

    public PhoneEntity(int id, String name, String model, String brand, double cost, int cameraMP, String dor) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.brand = brand;
        this.cost = cost;
        this.cameraMP = cameraMP;
        this.dor = dor;
    }

    public PhoneEntity(String name, String model, String brand, double cost, int cameraMP, String dor) {
        this.name = name;
        this.model = model;
        this.brand = brand;
        this.cost = cost;
        this.cameraMP = cameraMP;
        this.dor = dor;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public double getCost() {
        return cost;
    }

    public int getCameraMP() {
        return cameraMP;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setCameraMP(int cameraMP) {
        this.cameraMP = cameraMP;
    }

    public void setDor(String dor) {
        this.dor = dor;
    }

    public String getDor() {
        return dor;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", cost=" + cost +
                ", cameraMP=" + cameraMP +
                ", dor='" + dor + '\'' +
                '}';
    }
}
package task_17;

import java.io.Serializable;

public class Car implements Serializable {
    private String brand;
    private int maxSpeed;
    private String country;

    public Car() {}

    public Car(String brand, int maxSpeed, String country) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.country = country;
    }


    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) { this.maxSpeed = maxSpeed; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", maxSpeed=" + maxSpeed +
                ", country='" + country + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return maxSpeed == car.maxSpeed &&
                brand.equals(car.brand) &&
                country.equals(car.country);
    }

    @Override
    public int hashCode() {
        int result = brand.hashCode();
        result = 31 * result + maxSpeed;
        result = 31 * result + country.hashCode();
        return result;
    }
}

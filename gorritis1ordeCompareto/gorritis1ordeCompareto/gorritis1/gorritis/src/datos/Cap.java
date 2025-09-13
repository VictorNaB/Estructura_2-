/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datos;

/**
 *
 * @author DOCENTE
 */
public class Cap {
    private int code;
    private float price;
    private String color;
    private String brand;

    public Cap(int code, float price, String color, String brand) {
        this.code = code;
        this.price = price;
        this.color = color;
        this.brand = brand;
    }
    
    

    /**
     * @return the code
     */
    public int getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "Cap{" + "code=" + code + ", price=" + price + ", color=" + color + ", brand=" + brand + '}';
    }
    
    /**
     * @param code the code to set
     */
    public void setCode(int code) {
        this.code = code;
    }

    /**
     * @return the price
     */
    public float getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(float price) {
        this.price = price;
    }

    /**
     * @return the color
     */
    public String getColor() {
        return color;
    }

    /**
     * @param color the color to set
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @return the brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * @param brand the brand to set
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
}

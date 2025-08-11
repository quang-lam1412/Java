
package data;


public class Disk extends Shape{
    private double radius;
    public static final double PI = 3.14;

    public Disk(String owner, String color, double radius) {
        super(owner, color);
        this.radius = radius;
    }
    //getter
    public double getRadius() {
        return radius;
    }

    @Override
    public double getPerimeter() {
        return PI*2*radius;
    }

    @Override
    public double getArea() {
       return PI*radius*radius;
    }

    @Override
    public void paint() {
        String str = String.format("Disk     |%-10s|%-10s|%5.2f|%5.2f|%5.2f",
                owner, color, radius, getPerimeter(), getArea());
        System.out.println(str);                                
    }
}

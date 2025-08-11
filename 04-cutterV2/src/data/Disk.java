package data;

public class Disk {
    private double radius;
    public static final double PI = 3.14;
    //static: nghĩa là k thuộc sở hữu của object nào cả
    //          thuộc về khuôn, các object xài chung
    //final: không cho cho chỉnh sữa nữa => hằng số
    //tạo phễu

    public Disk(double radius) {
        this.radius = radius;
    }
    //getter
    public double getRadius() {
        return radius;
    }
    //getter chu vi
    public double getPerimeter() {
        return 2*PI*radius;
    }
    //getter diện tích
    public double getArea() {
        return PI * Math.pow(radius, 2);
    }
    //showInfor: paint
    public void paint(){
        String str = String.format("Disk    |%5.2f|%5.2f|%5.2f",
                        radius, getPerimeter(), getArea());
        System.out.println(str);
    }
}

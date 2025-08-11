package data;
//0.tạo class con
//1. khai báo đặc tính riêng của con

import java.security.acl.Owner;

//2. cho con nhận cha bằng "extends"
//3. tạo phễu: constructor
//4. làm phần việc mà cha giao cho mình nếu có
//      bổ sung code cho abs method của cha nếu có
//          nếu mà mình k bổ sung thì mình sẽ trở thành abs class
//      nếu k có abs method thì làm gì? xem cái nào cần độ thì độ

public class Rectangle extends Shape{
    protected double width;
    protected double height;
    //tạo phễu

    public Rectangle(String owner, String color, double width, double height) {
        super(owner, color);
        this.width = width;
        this.height = height;
    }
    //super: new cha , new Shape
    //getter

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getPerimeter() {
        return (width + height)*2;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public void paint() {
        String str = String.format("Rectangle|%-10s|%-10s|%5.2f|%5.2f|%5.2f|%5.2f",
                owner, color, width, height, getPerimeter(), getArea());
        System.out.println(str);
    }
    
}

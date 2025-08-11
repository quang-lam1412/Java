package data;

public class Rectangle {
    protected double height;
    protected double width;
    protected String color;
    //tạo phễu

    public Rectangle(double height, double width, String color) {
        this.height = height;
        this.width = width;
        this.color = color;
    }
    //getter

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public String getColor() {
        return color;
    }
    //lấy chu vi
    public double getPermeter() {
        return (width + height)*2;
    }
    //lấy diện tích
    public double getArea() {
        return width * height;
    }
    //method showInfor: paint
    public void paint(){
        String str = String.format("Rectangle|%5.2f|%5.2f|%5.2f|%5.2f|%-10s", 
                height, width, getPermeter(), getArea(), color);
        System.out.println(str);
    }

}

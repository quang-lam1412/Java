package data;


public class Square extends Rectangle{

    public Square(String owner, String color, double edge) {
        super(owner, color, edge, edge);
    }
    //super new cha | new Rectangle
    @Override
    public void paint() {
        String str = String.format("Square   |%-10s|%-10s|%5.2f|%5.2f|%5.2f|%5.2f",
                owner, color, width, height, getPerimeter(), getArea());
        System.out.println(str);
    }
    //viết thêm
    public void drawTitle(){
        System.out.println("I luv u");
    }
}











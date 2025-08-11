
package data;

public class Square extends Rectangle{

    public Square(double edge, String color) {
        super(edge, edge, color);//này nó có data sẽ đưa cho cha của nó
    }
    //super: new Cha : new Rectangle
    //method showInfor: paint
    @Override
    public void paint(){
        String str = String.format("Square   |%5.2f|%5.2f|%5.2f|%5.2f|%s", 
                height, width, getPermeter(), getArea(), color);
        System.out.println(str);
    }
}

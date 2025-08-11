package data;
//Shape là class cha của mọi hình
//cha của tam giác, cha của hình tròn, cha của hình chữ nhật
//nếu Shape là cha nó phải làm gì ?
//Class cha chỉ được chứa những điểm chung của các con mà thôi
public abstract class Shape {
    protected String owner;//ng sở hữu
    protected String color;
    //tạo cái phễu
    public Shape(String owner, String color) {
        this.owner = owner;
        this.color = color;
    }
    //getter
    public String getOwner() {
        return owner;
    }
    
    public String getColor() {
        return color;
    }
    //
    public abstract double getPerimeter();
    public abstract double getArea();
    public abstract void paint();
    //tại sao không viết công thức cho diện tích và chu vi ở đây?
    //  không có công thức chung cho tất cả các hình
    //  vậy thì nếu anh bỏ 1 công thức bất kỳ vào đó
    //      các thằng con sẽ kế thừa , và nó k đúng với tất cả thằng con
    //      sai logic
    // => bỏ trống =? abs method
    // class có abs method => abs class 
    //tại sao lại có abs method?. thì nó bởi j k có công thức chung
     
}

//***abs class như cái khuôn bị thủng
//=> abs class không có khả năng đúc ra object
//      vì object tạo ra sẽ k xài đc mấy method abs đó

//vậy muốn dùng abs class để đúc object ngta dùng gì?
//class trung gian: cho class khác kế thừa Shape
//  và bổ sung code cho các abs method của Shape
//      nếu bổ sung được hết thì có thể dùng class trung gian này
//          để đúc object

//  điều gì xảy ra nếu class trung gian k bổ sung code
//      thì class trung gian đó sẽ bị trở thành abs class
//      và chờ 1 class khác kế thừa nó và bổ sung code

//abs class k tạo được object
//nhưng mà nếu cố chấp thì ta vẫn làm được
//      => kỹ thuật anonymous

/*
abs class Shape(){
    abs method getPerimeter();
    abs method getArea();
    abs method paint();
}

abs class Rectangle(){
     method getPerimeter(); (w+h)*2
     method getArea(); w * h
     abs method paint();
}

class Square(){
     method getPerimeter(); (w+h)*2
     method getArea(); w * h
     method paint(); asdasd
}


*/



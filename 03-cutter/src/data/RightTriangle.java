//RightTriangle : tam giác vuông
package data;
//Triangle và RightTriangle có thể sống độc lập
//Phân biệt ai cha ai con
//trong java có mối quan hệ kế thừa cha con "is a"
//Triangle is a RightTriangle sai
//RightTriangle is a Triangle
//      con             cha
//tại sao phải kế thừa ? (ý nghĩa của kế thừa là gì)
//những gì mà người tiền bối đã làm tối rồi thì nên kế thừa,
//  xài lại để đỡ viết code
//  những gì mà họ làm chưa tốt với mình thì mình phát triễn tiếp
//      mở rộng
//  "kế thừa cái tốt, phát triển cái chưa tốt"
//extends: mở rộng
//1. class cha sở hữu những cái chung
//2. class con sẽ chứa cái riêng của nó
public class RightTriangle extends Triangle{//extends là mở rộng, đc là tam  giác
    //vuoong là phiên bản mở rộng tam giác thường
    
    //thuộc tính riêng của tam giác vuông là gì, thì liệt kê ra
    //tạo cái phễu
    public RightTriangle(double edgeA, double edgeB) {
        super(edgeA, edgeB, Math.sqrt(edgeA*edgeA + edgeB*edgeB));
        
    }
    //super: new Cha : new Triangle
    //method showInfor:
    @Override
    public void showInfor(){
        String str = String.format("RightTriangle|%5.2f|%5.2f|%5.2f|%5.2f|%5.2f",
                        edgeA, edgeB, edgeC, getPerimeter(), getArea());
        System.out.println(str);
        
    }
//giải thích vì s cn có 2 hàm showInfor của cha và của nó 
//độ mà nó bt và nó sài của nó k sài của cha vì cn no bự hơn cha nó kế thừa cha
//nên nó vượt mặt lên kiểu nhìn ngang thì thấy cả 2 nhưng nhìn trưc tiếp thì 
//chỉ thấy con bự hơn nên che mất cha
    
}
//class con to hay nhỏ hơn class cha ? to hơn
//con kế thừa cha, cha cho con hết những gì cha có
//con còn có thêm những cái riêng của nó nữa

//trong constructor của con có new Cha
//=> muốn tạo con thì phải tạo thằng cha bên trong trước

//Override và OverLoad
//Override là gì?
//chỉ xuất hiện trong mối quan hệ cha con is a
//Khi con độ hàm của cha
//tạo ra 1 hàm khác cùng tên với hàm của cha khác para hoặc body


//Overload là gì ?
//không quan tâm mối quan hệ
//chỉ cần hàm cùng tên khác para thì có overload










package runtime;

import data.Disk;
import data.Rectangle;
import data.Shape;
import data.Square;
//mảnggggggggggggggg

public class Program {
    public static void main(String[] args) {
        //tạo 1 cái mảng chứa đc rec, square, disk
        Shape ds[] = new Shape[4];
        ds[0] = new Disk("Tía", "Tím", 2.0);
        ds[1] = new Rectangle("Hường", "Hồng", 2, 3);
        ds[2] = new Square("Lục", "Green", 5);
        //gián tiếp
        Disk d = new Disk("Mợ", "Đỏ", 5);//cái khuôn(class)Disk, d là biến cn trỏ = new Disk();là cái phễu(contructor)cái 
        //d nằm ở stack nó trỏ đến vùng heap, mỗi lần new là tạo 1 vùng nhớ bự
        //[stack d(địa chỉ)]       [heap:owner,color..(giá trị)) {
        //       |                   ^ 
        //       \-------------------|
        ds[3] = d;
        
        for (Shape item : ds) {//gọi tất cả những thằng trng mảng là item|dưa 1 cái mảng
            item.paint();
        }
        /*
        muốn tạo ra 1 object cần gì?
            cái khuôn - class
            cái phễu  - constructor
            biến con trỏ = new ??
            Square sq = new Square(?,?,?);sq trỏ vào new Square
        
        vậy thì object của 1 class con thì tạo như nào?
            y chang, chẳng khác gì, cũng là khuôn, phểu, biến con trỏ
            Square sq = new Square(?,?,?);
        
        Tuy nhiên nếu ta phân tích sâu hơn về object con
        new con sẽ có new cha bên trong
        mục đích: 
            giúp cho thằng con có tất cả những gì cha có
            bản thân của class con hay cha đều có thể độc lập
            nhưng để nhận cha con, thì thằng con cho cha những
                điểm chung
                vì vậy kế thừa là lúc nó lấy lại những thứ đó
                thừa hưỡng những nhiều người khác đã làm tốt
        object con nếu ta phân tích sẽ là:
        Square sq1 = new Square();
                        new Rectangle() + code của riêng con
        
        objectcon =     new cha     +   code của riêng con
                        super
                        di chuyền       extends(vùng biến dị)
                        inherit
        
        //nếu cha là abs class thì sao ?
        objectCon = new cha + code của riêng con + code cho abs method của cha
        bản thân của abs class không tạo được object
            nó cần class trung gian
        nhưng mà mình lười, lười tạo class trung gian
        mình cứ thích dùng cái khuôn bị thủng để đúc
        sẽ đúc được => kỹ thuật anonymous/ mượn gió bẻ măng
        khi nào dùng anonymous?
            dùng khi muốn tạo object từ cái khuôn bị thủng mà k thông
            qua class trung gian
        
            ưu điểm: tạo nhanh, k qua trung gian, đỡ đặt tên
                        tạo object trược tiếp bằng abs class
            nhược điểm: mỗi lần dùng là mỗi lần implement
                            cao tay lắm thì copy(bị lập code)
        */
        
        //kỹ thuật anonymous
        Shape xxx = new Shape("XXX", "Da") {
            @Override
            public double getPerimeter() {
                return 12;
            }
            
            @Override
            public double getArea() {
                return 200;
            }
            
            @Override
            public void paint() {
                String str = String.format("XXXX|%-10s|%-10s|%5.2f|%5.2f",
                        owner, color, getPerimeter(), getArea());
            }
        };//class anonymous{}
        
        
        //Drift: con trỏ của object 
        Rectangle r1 = new Rectangle("R1", "Tím", 2, 5);
        Square s1 = new Square("S2", "Vàng", 4);
        Rectangle r2 = new Square("R2", "Đỏ", 10);
        r2.paint();//in ra Square
        //r2. sẽ k có drawTitle()
        // khi ta new con thì bên trong đã có new cha
        // new Square là đã có drawTitle
        //nhưng r2 là con trỏ dành cho Rectangle , nên nó k đủ dài
        //để sờ vào drawTitle vì DrawTitle là 1 method riêng
        //nên dù có nhưng k dùng được
        //khai cha new con
        //=> xài đc override method, nhưng k sài đc hàm riêng của con 
        
        //kỹ thuật drift: ép kiểu
        Square tmp = (Square)r2;
        tmp.drawTitle();
        //viết tắt
        ((Square)r2).drawTitle();
        
    }
}









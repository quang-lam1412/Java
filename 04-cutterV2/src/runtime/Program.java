package runtime;
//muốn lưu trữ hình chữ nhật và hình vuông
//Rectangle(height, width, color)
import data.Disk;
import data.Rectangle;
import data.Square;
//mảnggggggggggggggggggggggggggg
//Square
//Rectangle is a Square sai
//Square is a Rectangle
// con          cha
public class Program {
    public static void main(String[] args) {
        Rectangle re1 = new Rectangle(2, 5, "Tím");
        Square sq1 = new Square(5, "Hường");
        Rectangle re2 = new Square(6, "Đỏ");//tạo 1 hcn từ khuôn hình vuông:ok
        //ngược lại thì sai
        //Square sq2 = new Rectangle(0, 0, color); sai
        //khai cha new cha thì bth
        //khai cha new con thì bth
        //k đc khai cn new cha
        Rectangle ds[] = new Rectangle[3];
        ds[0] = re1;
        ds[1] = sq1;
        ds[2] = re2;
        
//        for(int i = 0 ; i <= ds.length - 1; i++){
//            ds[i].paint();
//        }
        //for each
        for (Rectangle item : ds) {//ds là đưa danh sách ct chạy từ đầu đến 
            //cuối , mỗi 1 thằng ở vị tri t đều gọi nó là item.mỗi ite thì t sẽ 
            //in ra
            item.paint();
        }
        Disk di1 = new Disk(7);
        di1.paint();
    }
}
//tạo giúp hình tròn
package runtime;
//có nhu cầu là lưu trữ các hình tam giác
//chế ra kiểu dữ liệu mới tam giác(chế cái khuôn để đúc - class)

import data.RightTriangle;
import data.Triangle;

public class Program {
    public static void main(String[] args) {
        //tạo tam giác đầu tiên
        Triangle tr1 = new Triangle(3, 4, 6);
        //new Triangle ? sử dụng cái phễu Triangle
        tr1.showInfor();
        //lưu tam giác vuông thì sao ?
        //Triangle tr2 = new Triangle3, 9, );
        //tạo tam giác vuông bằng cái khuôn tam giác cũng oke
        //nhưng mà nó phù hợp với các tam giác có số đẹp
        //còn những tam giác số xấu cần tính, thì k nên
        //ta nên tạo thẵng 1 cái khuôn chuyên đúc các tam giác vuông
        //  và nó chỉ cần nhận vào 2 cạnh, tự tính cạnh huyền
        RightTriangle rtr1 = new RightTriangle(3, 9);
        rtr1.showInfor();
    }
}


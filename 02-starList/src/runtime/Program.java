  package runtime;

import data.Star;

public class Program {
    public static void main(String[] args) {
        //từ Star đúc ra object đầu tiên là Sơn Tùng
        Star mtp = new Star("Nguyễn Thanh Tùng" , 1994, "Nam",
                                "Cơn mưa ngang qua");
        Star khoi = new Star("Khoi", 18, "nam", "lam");
        //new Star gọi phểu Star
        
        mtp.showInfor();
        Star chipu = new Star("Nguyễn Thùy Chi", 1993, 
                                    "Nữ", "Chiếc Ố");
        chipu.showInfor();  
        
        //mtp.name = "Lệ Rơi";//SET: là đổi lại giá trị của ngta
        //System.out.println("Tôi tên " + mtp.name);//GET: lấy cái đó in ra
        mtp.setName("Tùng Sơn", 1);
        System.out.println("Tôi tên " + mtp.getName());
        
        //thêm static cho gender
        //quản lý ngọc trinh
        //static mà nó sẽ lấy giá trị cuối cùng của obj, chứ k lấy cái showinFor. 
        Star ngoc = new Star("Trần Thị Ngọc Trinh", 1989,
                                "Nữ", "Vòng eo 56");
        ngoc.showInfor();
        
        Star diep = new Star("Lê Mười Điệp", 1999,
                            "Nam", "a++ + ++a");
        diep.showInfor();
        
        Star duong = new Star("Lê Mười duong", 1999,
                            "nữ", "a++ + ++a");
        diep.showInfor();
        ngoc.showInfor();
        System.out.println("Dạ anh, em là " + ngoc.gender);
    }
}








/*
    Lý thuyết
    Modifier
1.access Modifier   
    +public: phạm vi truy cập rộng nhất, ở đâu cũng xài được
    +private: mỗi mình nó thôi, k ai truy cập được
    +default: phạm vi nhìn trong packages
    +protected: giống public nhưng chỉ cho class con xài thôi

2.non-access Modifier
    +final: class, method, props
        final class : class này k có khả năng nhận con
        final method: cho kế thừa method cấm ghi đè 
                //override: vượt mặt và overwrite
        final props : hằng số
    +Static: tĩnh(đứng yên tại chỗ)
        sử dụng chung cho tất cả các đối tượng
        vd: class Student(name, yob, mark, static nameRoom = 'Điệp')

    +abstract : trừu tượng
        abstract method: hành động không định nghĩa
        1 class bth mà có abs method thì class đó là abs class
        1 abs class thì k nhất thiết phải có abs method

class abstract cha(){
    method thành công(){ 
        phải có xe mec màu xanh
    }
    method yêu(){
        Sờ
    }
    abstract method ăn trừng();
}




//vd: bán trà sữa
class Cha(){
    final method nấu trà sữa(){
        nấu cực ngon bằng than tre
    }
}

class Con(){
override: vượt mặt
    method nấu trà sữa(){
        nấu cực ngon bằng than tre
        đường hóa học, ma tóe
    }
}





//vd
class là tạo ra object
class có khả năng nhận thằng class khác làm con









class Ông Nội(){
    protected Bà Nội
}

class Cha(){
    protected money = 100;
}

class Con(){
    người yêu
}







pks runtime
    class Program

pks data
    public class Student
    class Car
*/








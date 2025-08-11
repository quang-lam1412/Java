package runtime;

public class Program {
    public static void main(String[] args) {
        //mình có 2 vùng nhớ quan trọng 
        //heap(lưu obj)và stack int a = 10(luuw heap)
        //stack giống thanh ram chỉ 4,8,16,32gb.
        //heap nó giống ổ ứng lưu đc 512,1024gb
        int a = 10;//Primitive, 4byte 4* 8 byte,lưu stack
        //a. chấm không được
        //Wrapper Class
        Integer b = new Integer(10);
        //new Integer(10) tạo ra 1 object có core(lõi) là 10
        //b là 1 con trỏ trỏ vào object vừa tạo đó
        //vậy b không phải là 10
        
        //a khác j b?
        //a là primitive , bản thân đã rất nhỏ rồi
        //nó k thể tách nhỏ đc nx
        // => nhỏ ít dung lượng
        
        //b là object có core(lõi) là 10
        //b tốn dung lượng hơn -> có nhiều method đi kèm
        //nhiều method để sử lý core(ép kiểu )
        
        //để xử lý core
        //Integer b = new Integer(10);
        //gói 10 vào object được tạo ra từ Wrapper Class
        //boxing: đóng gói
        //boxing diễn ra khi wrapper class bằng primitive
        
        
        System.out.println("a = " + a);//10
        System.out.println("b = " + b);//auto-unboxing
        //java tự mở object và lấy core để in màn hình
        //nếu không có cơ chế này thì nó sẽ in ra địa chỉ
        //dẫn đến object có core là 10
        System.out.println("b = " + b.toString());//10
        
        
        int c = b;//auto-unboxing
        //mở object b lấy core đưa cho c
        //nếu mà k có cơ chế này thì c lưu địa chỉ
        
        Integer d = 2000; //pool
        System.out.println("sum =" + (a + d));//2010
        //tại vì auto-unboxing 
        
        //auto-unboxing nó giúp cho các thao tác giữa
        //primitive và wrapper class hoạt động như 
        // 2 biến primitive bình thường
        
        a = 2000;//primitive
        b = 2000;//wrapper
        d = 2000;//wrapper
        
        System.out.println(a == b); //true
        //primitive == wrapper class là so về giá trị
        //vì wrapper class sẽ auto-unboxing
        
        System.out.println(b == d); //false
        //wrapper class == wrapper class là so về địa chỉ
        //object so với object luôn là so địa chỉ
        
        //vậy muốn so sánh 2 giá trị của 2 object thì sao ?
        //.equal() (true|false)       .compareTo() (1,0,-1)
        System.out.println(b.equals(d));//true
        System.out.println(b.compareTo(d));//0
    }
}
/*
Bài hôm này hc về wrapper class 
    ví dụ int a = 10; và integer b = new integer
    hai cái này có giá trị bẳng 10 khi in nhung nó khac nhau
    1 cái là primitive 1 cái là obj. thường thì mình in b ra
    chỉ ra đc điạ chỉ vì b nó lưu địa chỉ của ở vùng stack 
    trỏ đến vùng heap có obj và obj này bên trng có giá trị là
    10. nhưng không java có cơ chế auto-unboxing nên nó sẽ tự
    mở obj lấy giá trị nên khi mình in ra nó là 10 chứ k phải đi
    địa chỉ của obj đó. và cơ chế auto - boxing diễn ra khi obj
    có gía trị bằng vs primitive

    Và khi mình gõ System.out.println("b = " + b);//auto-unboxing
    nhưng thật sự là nó như thế này:System.out.println("b = " + b.toString());//10
    b.tosString là 1 cái hàm in ra tất cả các thuộc tính của 
    một obj dưới dạng chuỗi, và trng b có 1 thuộc tính duy nhất 
    là 10 nên nó in đc có số 10. auto-unboxxing ccos cơ chế tư 
    đong nên k cần .toString j cả viết để hiểu thêm.

    int c = b;//auto-unboxing
    mở object b lấy core đưa cho c
    nếu mà k có cơ chế này thì c lưu địa chỉ.
    
    viết bth viết Integer d = new Integer(2000);
    Viết tắt Integer d = 2000; //pool
    cách viết khác nhau là ngắn hơn, khác tên. new ở đâu dùng 
    phễu ở đó new interger dùng phễu integer. thằng dưới k có
    phễu mà có chơ chế tên là pool. cơ chế này là j.....................................................................................
    
    auto-unboxing nó giúp cho các thao tác giữa
    primitive và wrapper class hoạt động như 
    2 biến primitive bình thường

    và chỉ có wrapper class tương tác vs primitive thì nó tự
    mở cái hộp ra so sánh chỉ có vs primitive thoi nha
    a = 2000;//primitive
    b = 2000;//wrapper
    d = 2000;//wrapper
    a == b đúng vì wrapper vs primitive hì nó so sánh giá trị
    còn b == d là sai này là 2 wrapper class thì nó so sánh
    về địa chỉ. vậy mún wrapper class nó so sánh về giá trị thì
    sao ta có hai cách 1 dùng thì .equal() thằng này sẽ trả cho chug
    ta giá trị t|f còn thằng thứ 2 .compareTo() trả cho ta(1,0,-1)
    Syntax
    System.out.println(b.equals(d));//true
    System.out.println(b.compareTo(d));//0
    
    và wrapper class thì mình k phải mún tạo ra là đc. kiểu VD
    Vợ lam = new Vợ(10) (này có thể là 1 obj nhung k thể là wrapper class
    vì wrapper class nó chỉ là vầy 

  nguyen |wrapper
    char  Character
    byte  Byte
    short Short
    int   Integer
    long  Long
    float float
    double Double
    boolean Boolean
    string String
    nó phải là kiểu dữ liệu primitive. va wrapper class có nhiều method,

    
    

*/

package data;

import java.util.Scanner;

public class Person {
    //props
    private String name;
    private String gender;
    private int yob;
    //constructor: cái phễu
    public Person(String name, String gender, int yob) {
        this.name = name;
        this.gender = gender;
        this.yob = yob;
    }
    //overload
    public Person() {//phễu rỗng: tạo ra object k có thông tin
    }
    
    //getter
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getYob() {
        return yob;
    }
    
    //method: showInfor
    public void showInfor(){
        System.out.printf("|%s|%s|%d",name, gender, yob);
    }//cố tình viết thiếu \n để nó không xuống hàng
    
    //method inputInfor
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Nhập tên: ");
        this.name = sc.nextLine(); // giúp nhập String
        
        System.out.println("Nhập giới tính: ");
        this.gender = sc.nextLine();
        
        System.out.println("Nhập năm sinh: ");
        this.yob = sc.nextInt();
    }
}

//1.tạo object bằng cách:
//      1. thu thập giá trị + constructor đầy đủ
//      2. constructor rỗng + hàm inputInfor
//          để tạo object rỗng, và xin giá trị sau

//2.Setter thông minh

/*
class person có 2 cái phễu
1 cái bỏ đầy đủ thông tin 
1 cái thì k có properti j, cái phễu rỗng cái này ng ta gọi override
vì nó chung tên khác đầu vào(k phải overload vì k có mối qh cha cn)
nếu đưa gọi phễu person đưa 3 giá trị nó chạy cái đầu k đưa j hết nó chạy cái 2

public void inputInfor
hàm này công dụng kêu ng dùng nhập giá trị và có đc giá trị
nó sẽ lấy giá trị đó bỏ vào cái ngăn cho mình
mình phải viết hàm này để mình có thể nhập cái này kia k phải viết lại code qa nhiều
và cái hàm này nhập sài như nào ms hay
nếu ta dùng cái phễu đầy đủ thông tin ta tạo ra đc 1 cái obj đủ thông tin nên mình k cần nhập giá trị j cả
nhưng có cách khác là tạo ra 1 đối tượng có 3 cái ngăn và 3 ngăn đó chưa có giá trị
thì mình dùng hàm inputInfor nhập giá trị vào cái obj mà đc tạo ra từ cái phễu rỗng có 3 ngăn
Tóm lại cách 1 thì mình nhập từ program r chạy chương trình vào cái đủ giá trị.
còn cách 2 là mình chạy chương trình r cho người dùng nhập giá trị vào phễu rỗg

tại sao mình k đem hàm inputInfor vào cái phễu rỗng vì nếu
đem vào đó thì khi mình muốn tạo ra một obj rỗng thì k đc vì t gọi 
là nó bắt nhập mà đau phải lúc nào mình cx mún obj cái giá trị
ví dụ mình có vợ mình nhưng mún làm giấy khai sinh nhưng mà mình chưa bt giới tính thì 
mình tạo v để chờ và nếu mình bỏ inputInfor vào thì nó cx gaanfgioongs cái phễu kia r
*/



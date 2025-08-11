package data;
//Student nhận Person làm cha thì
//Student sẽ có name, gender, yob

import java.util.Scanner;

//vui lòng không liệt kê lại
public class Student extends Person{
    //props
    private String id;
    private float gpa;
    private String email;
    //constructor
    public Student(String id, float gpa, String email,
            String name, String gender, int yob) {
        super(name, gender, yob);
        this.id = id;
        this.gpa = gpa;
        this.email = email;
    }//super : new cha => new Person(name, gender, yob);
    
    public Student() {//phễu rỗng//overload
    }
    
    //getter
     public String getId() {
        return id;
    }

    public float getGpa() {
        return gpa;
    }

    public String getEmail() {
        return email;
    }
    //setter thông minh cho id
    //setter thông minh hàm nhận vào 1 value
    //nếu value valid thì gán và return true
    //nếu value invalid thì chữi return false
    public boolean setId(String id) {
        if(!id.isEmpty()){
            this.id = id;
            return true;
        }else{
            System.out.println("Id không bỏ trống, nhập lại: ");
            return false;
        }  
    }
    //setter thông minh cho gpa
    public boolean setGpa(float gpa) {
        if(gpa >= 0 && gpa <= 10){
            this.gpa = gpa;
            return true;
        }else{
            System.out.println("Điểm không hợp lệ, nhập lại: ");
            return false;
        } 
    }
    //setter thông minh cho email

    public boolean setEmail(String email) {
        if(!email.isEmpty() && email.contains("@")){
            this.email = email;
            return true;
        }else{
            System.out.println("Email không hợp lệ, nhập lại: ");
            return false;
        }
    }
    
    
    
    //method 

    @Override
    public void inputInfor() {
        Scanner sc = new Scanner(System.in);
        
        super.inputInfor();//inputInfor() này của cha
        //cha giúp em nhập name, gender, yob
        
        //em nhập thêm id, gpa, email
        System.out.println("Nhập id: ");
//        while(true){
//            String id = sc.nextLine();
//            boolean check = setId(id);
//            if(check == true) break;
//        }
        while(!setId(sc.nextLine()));
        
        System.out.println("Nhập gpa: ");
        //this.gpa = sc.nextFloat();//sai vì bị trôi lệnh
        //Wrapper.parse + nextLine();
        //this.gpa = Float.parseFloat(sc.nextLine());
        while(!setGpa(Float.parseFloat(sc.nextLine())));
        
        
        System.out.println("Nhập email: ");
        while(!setEmail(sc.nextLine()));
    }

    @Override
    public void showInfor() {
        super.showInfor();
        //in thêm id, gpa, email
        System.out.printf("|%s|%f|%s\n", id, gpa, email);
    }
    
    //thêm method check học bổng
    public boolean hasScholarship(){
        return this.getGpa() >= 8;
    }
}
/*
class student là class mở rộng của person
khi mình insert code cái phễu thì nó sẽ hỏi mình là muốn chọn cái phễu của new
cha hay phễu của mình, thì mình chọn của cha vì bên cha có 2 cái phễu mình muốn dùng cái phễu 
đủ thông tin hay dùng cái phễu rỗng , nhng mình chọn cái phễu đủ thông tin, và sau
đó mĩnh tạo tên cái phễu rỗng nx, thường thì như v sẽ tốt
và nếu mình dùng cái phễu rỗng vs mục đích để ng đùng nhập thông tin vào
mình phải viết hàm showinfor sao mặc dù mình kế thừa của person có hàm showinfor r nhưng nếu k viết
mình dùng của cha thì mình chỉ có 3 thuộc tính nhưng mình có tới 6 thuốc tính nên cần phải độ lại
tai insert code bấm vào override method và cx độ lại hàm inputinfor lun vì của có nhập 3 tt thôi mình 6
thông tin

 public void showInfor() {
        super.showInfor(); này là hàm cha đã in 3 thông tin giờ mình chỉ in thêm 3 thông tin nx thoi
        đó là mục đích hàm show infor cha mình k xuống hàng giờ mình in 6 thông tin cx hàng lun
        System.out.printf("|%s|%f|%s\n", id, gpa, email);

 Scanner sc = new Scanner(System.in);
        super.inputInfor();
        this.name = sc.nextLine(); 
        sintax nhập nè

this.gpa = sc.nextFloat();
nếu nhập gpa v sẽ k đc nó sẽ k cho nhạp email. này hiện tượng trôi lệnh giống bên C ta gặp v sẽ dùng fflush để 
giải quyết xóa ik ký tự space để nhập ký tự khác còn ở đây ta dùng 
Wrapper.parse + nextLine(); thì nó sự lý đc

this.gpa = Float.parseFloat(sc.nextLine());này nghĩa là nhận vào 1 chuỗi ép kiểu cái chuỗi thành float, thay vì nhập 
vào 1 con float thì nhập vào 1 chuỗi vào ép kiểu thành float. khi nó ép kiểu nó bỏ ik ký tự đặc biệt. và
số thì mình nên viết kiểu này còn chữ thì bth nextLine bth, này nó chữ ép kiểu về \n.
cái này ms chỉ cho nhập thôi chưa chcanwj nhập sai, setter thông minh giúp chặn giá trị nhập sai
//setter thông minh cho id
    //setter thông minh hàm nhận vào 1 value
    //nếu value valid thì gán và return true
    //nếu value invalid thì chữi return false
public boolean setId(String id) {
        if(!id.isEmpty()){
            this.id = id;
            return true;
        }else{
            System.out.println("Id không bỏ trống, nhập lại: ");
            return false;
        }  
    }


//        while(true){
//            String id = sc.nextLine();
//            boolean check = setId(id);
//            if(check == true) break;
//        }tạo vòng lặp vô tận kêu ng nhập id cầm cái id đó
vào setid thử ok chưa r thì nó đng thì đc true mà true thì lưu
vao check do kiểu dữ liệu này boolean r xuống if nếu if đng thì nó thực hiện lệnh break;
cách viết khác    while(!setId(sc.nextLine()));
sc.nextline là kêu ng nhập nếu ng ta nhập đúng thì vào cái setId
nó sẽ là true mà ngược là là false nếu while gặp false thì dừng gặp
này chỉ ms là nhập id thôi , 
giờ mình viết cho gpa
//setter thông minh cho gpa
    public boolean setGpa(float gpa) { này là ép đúng form
        if(gpa >= 0 && gpa <= 10){
            this.gpa = gpa;
            return true;
        }else{
            System.out.println("Điểm không hợp lệ, nhập lại: ");
            return false;
        } 
    }
while(!setGpa(Float.parseFloat(sc.nextLine()))); hàm nhập
//setter thông minh cho email

    public boolean setEmail(String email) {
        if(!email.isEmpty() && email.contains("@")){nếu email khác rỗng và chứa @ thì true
            this.email = email;
            return true;
        }else{
            System.out.println("Email không hợp lệ, nhập lại: ");
            return false;
        }
    }
isEmpty: rỗng
contains: có 
while(!setEmail(sc.nextLine())); // hàm nhập

return this.getGpa() >= 8;này nó sẽ trả ra kq true hoặc fasle 
nếu v thì ta ném kq ra là ok 


*/

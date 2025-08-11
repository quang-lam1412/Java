package data;

import java.util.ArrayList;
import java.util.Scanner;

public class Author {
    //props
    private String name;
    private String nickname;
    private int yob;
    //constructor
    public Author() {//phễu rỗng để ng dùng nhập thông tin
    }

    public Author(String name, String nickname, int yob) {
        this.name = name;
        this.nickname = nickname;
        this.yob = yob;
    }

    public Author(String nickname) {
        this.nickname = nickname;
    }
    
    //getter
    public String getName() {
        return name;
    }

    public String getNickname() {
        return nickname;
    }

    public int getYob() {
        return yob;
    }
    
    //tạo hàm nhập thông tin
    public void inputInfor(){//nhập name, yob
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên của tác giả: ");
        this.name = sc.nextLine();
        
        System.out.println("Nhập năm sinh của tác giả: ");
        this.yob = Integer.parseInt(sc.nextLine());
    }
    //overload: nickname(cấm trùng), name, yob
    public void inputInfor(ArrayList<Author> authorList){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập nickname(bút danh) cho tác giả: ");
        while(true){
            String inpNickname = sc.nextLine();
            //tìm xem inpNickname đã có tác giả nào sử dụng chưa
            boolean isDup = false;
            for (Author author : authorList) {
                if(author.getNickname().equals(inpNickname)){
                    isDup = true;
                }
            }
            if(isDup){
                System.out.println("Nickname có người dùng rồi!!!");
            }else{
                this.nickname = inpNickname;
                this.inputInfor();//nhập name, yob
                break;
            }
        }
    }
    
    public void showInfor(){
        System.out.printf("|%-25s|%-25s|%4d\n", name, nickname, yob);
    }
}
/*
Author
    name nickname yob;
    tạo phểu hàm không đối số
    tạo phểu có đối số 
    tạo phểu có đối số là nickname
    tạo getter không tạo setter
    tạo hàm nhập thông tin tác giả
    nhưng nếu tác giả đã tồn tại trong danh sách thì k cho
    ép nhập lại
    tạo hàm showInfor
*/
/*
public Author() {
    }
//phễu rỗng để ng dùng nhập thông tin

public Author(String name, String nickname, int yob) {
        this.name = name;
        this.nickname = nickname;
        this.yob = yob;
    }
tạo phễu full thông tin dùng khi có full dữ liệu

public String getName() {
        return name;
    }
dùng để dúc tác giả mà chỉ có cái tên

public void inputInfor(){//nhập name, yob
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên của tác giả: ");
        this.name = sc.nextLine();
        
        System.out.println("Nhập năm sinh của tác giả: ");
        this.yob = Integer.parseInt(sc.nextLine());
    }
wrapper class + nextline thiếu nickname đây mình cố tình


public void inputInfor(ArrayList<Author> authorList){//nhận vào danh sách các tác giả
        Scanner sc = new Scanner(System.in);//tạo hàm nhập
        System.out.println("Nhập nickname(bút danh) cho tác giả: ");
        while(true){//lặp vô tận
            String inpNickname = sc.nextLine();//mình lưu tên ng nhập vào inpNickname
            //tìm xem inpNickname đã có tác giả nào sử dụng chưa
            boolean isDup = false;//
            for (Author author : authorList) {//chạy hết mảng
                if(author.getNickname().equals(inpNickname)){nếu getNickname = vs inpNickname vừa nhập  
                    isDup = true;//thì isDup bằng false
                }
            }
            if(isDup){//isDup true thì nns có r
                System.out.println("Nickname có người dùng rồi!!!");
            }else{//còn lại bỏ inpNickname vào nickname
                this.nickname = inpNickname;
                this.inputInfor();//và kêu nhập name, yob
                break;// ngừng
            }
        }
    }
có 2 hàm giống nhau nhưng khác tham chiếu,này gọi là overload
nếu ta gọi hàm mà k đưa giá trị vào nó dùng cái trên, nhungư nế gọi 
hàm inoutinfor bỏ vào mảng các tác giả thì sẽ chạy hàm dưới, và ta 
sẽ cho nó cấm trùng nhập tên taccs giả cỏ thì kêu nhập lại
*/
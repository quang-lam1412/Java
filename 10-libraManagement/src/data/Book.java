
package data;

import java.util.Scanner;

public class Book{
    //props
    private String bookName;
    private String createAt;
    private String nickName;
    
    //constructor
    public Book() {//phễu rỗng
    }
   
    //phễu full
    public Book(String bookName, String createAt, String nickName) {
        this.bookName = bookName;
        this.createAt = createAt;
        this.nickName = nickName;
    }
    
    //getter
    public String getBookName() {
        return bookName;
    }

    public String getCreateAt() {
        return createAt;
    }

    public String getNickName() {
        return nickName;
    }
    
    //hàm nhập
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên của sách: ");
        this.bookName = sc.nextLine();
        
        System.out.println("Nhập ngày tạo sách: ");
        this.createAt = sc.nextLine();
        
        System.out.println("Nhập nickname(bút danh) của tác giả đã viết sách: ");
        this.nickName = sc.nextLine();
    }
    
    public void showInfor(){
        System.out.printf("|%-30s|%-15s|%25s\n", bookName, createAt, nickName);
    }
}
/*
Book
    bookName createAt nickName
    tạo có đối số và k có đồi số
    tạo getter
    tạo hàm input//nếu mà sách này có tác giả mà 
    có tên trong danh sách tác giả thì bỏ qua
    nếu tác giả của cuốn sách mà chưa có tồn tại trong ds
    thì thêm mới
*/
/*
    public Book() {//phễu rỗng để nhập
    }
   
    //phễu full nhập khi có full thông tin
    public Book(String bookName, String createAt, String nickName) {
        this.bookName = bookName;
        this.createAt = createAt;
        this.nickName = nickName;
    }
*/
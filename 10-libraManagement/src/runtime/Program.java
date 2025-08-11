package runtime;

import data.Author;
import data.Book;
import java.util.ArrayList;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        ArrayList<Author> auList = new ArrayList<>();
        ArrayList<Book> boList = new ArrayList<>();
        initData(auList, boList);
        
        Scanner sc = new Scanner(System.in);
        int choose;
        do{
            showMenu();
            //getChoose
            System.out.println("Nhập lựa chọn đi: ");
            choose = Integer.parseInt(sc.nextLine());
            //thực thi chức năng
            switch(choose){
                case 1:{
                    Book newBook = new Book();
                    newBook.inputInfor();//nhập  bookName, createAt, nickname
                    boList.add(newBook);//nhét sách mới vào danh sách
                    
                    //tìm xem có tác giả có nickname giống sách không ?
                    boolean isFind = false;
                    for (Author author : auList) {
                        if(author.getNickname().equals(newBook.getNickName())){
                            isFind = true;
                        }
                    }
                    
                    if(!isFind){
                        //tạo mới tạo giả
                        Author newAuthor = new Author(newBook.getNickName());
                        newAuthor.inputInfor();//nhập, name, yob
                        auList.add(newAuthor);
                    }
                    break;
                }
                case 2:{
                    for (Book book : boList) {
                        book.showInfor();
                    }
                    break;
                }
                case 3:{
                    Author newAuthor = new Author();
                    newAuthor.inputInfor(auList);//nickname, name, yob
                    auList.add(newAuthor);
                    break;
                }
                case 4:{
                    System.out.println("Bạn muốn tìm sách của nickname nào: ");
                    String key = sc.nextLine();
                    boolean isFind = false;
                    for (Book book : boList) {
                        if(book.getNickName().equals(key)){
                            book.showInfor();
                            isFind = true;
                        }
                    }
                    
                    if(!isFind){
                        System.out.println("Không có thông tin sách của tác giả");
                    }
                    break;
                }
                case 5:{
                    System.out.println("Hẹn gặp lại");
                    break;
                }
                default:{
                    System.out.println("Lựa chọn không hợp lệ!!!");
                    break;
                }
            }
        }while(choose != 5);
        
    }
    
    public static void showMenu(){
        System.out.println("---Menu---");
        System.out.println("1.Thêm sách mới   | 2.Hiển thị danh sách các sách");
        System.out.println("3.Thêm tác giả mới| 4.Tìm sách theo nickname");
        System.out.println("5.Thoát");
    }
    
    public static void initData(ArrayList<Author> auList,
                                ArrayList<Book> boList){
        auList.add(new Author("Ngô Kiến Huy", "Huy Quan Hoa", 1987));
        auList.add(new Author("Nguyễn Thùy Chi", "Chipu", 1994));
        auList.add(new Author("Lê Mười Điệp", "UncleTen", 1999));
        
        boList.add(new Book("Mãi mãi là xa lắm", "8-6-2023", "Huy Quan Hoa"));
        boList.add(new Book("Đừng làm mọi thứ phức tạp", "8-6-2023", "Chipu"));
        boList.add(new Book("Em cháy quá, phải dập thôi", "8-6-2023", "UncleTen"));
    }
}

/*
tạo chương trình quản lý thư viện
gồm 2 class sau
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
Book
    bookName createAt nickName
    tạo có đối số và k có đồi số
    tạo getter anh setter
    tạo hàm input//nếu mà sách này có tác giả mà 
    có tên trong danh sách tác giả thì bỏ qua
    nếu tác giả của cuốn sách mà chưa có tồn tại trong ds
    thì thêm mới
program:
    menu
    1.Nhập thông tin sách in ra màn hình
    2.Hiển thị thông tin sách ra màn hình
    3.Nhập thông tin tác giả
    4.Tìm kiếm sách theo bút danh
    5.Thoát
*/
/*
mảng      |ai đó(me)|cn trỏ (me)| tạo mảng ms
ArrayList<Author> auList = new ArrayList<>();
ArrayList<Book> boList = new ArrayList<>();

initData(auList, boList);//gọi hàm r đưa mảng

showMenu(); gọi hàm
            //getChoose
            System.out.println("Nhập lựa chọn đi: ");in
            choose = Integer.parseInt(sc.nextLine());//nhập số thì dùng parseInt

                    case 1:{
                    Book newBook = new Book();//nhập obj ms
                    newBook.inputInfor();//nhập  bookName, createAt, nickname cho sách
                    boList.add(newBook);//nhét sách mới vào danh sách
                    
                    //tìm xem có tác giả có nickname giống sách không ?
                    boolean isFind = false;
                    for (Author author : auList) {
                        if(author.getNickname().equals(newBook.getNickName())){
                            isFind = true;
                        }tuyệt ds các tác giả, tác giả nào có nicknme bằng sách thì tìm đc
                    }
                    case 2:{hiển thị thông tin sách ra màn hình
                    for (Book book : boList) {
                        book.showInfor();
                    }
                    break;
                }
                    case 3:{nhập thông tin tác giả
                    Author newAuthor = new Author();
                    newAuthor.inputInfor(auList);//nickname, name, yob
                    auList.add(newAuthor);
                    break;
                }
                case 4:{tìm danh sách theo tên tác giả
                    System.out.println("Bạn muốn tìm sách của nickname nào: ");
                    String key = sc.nextLine();
                    boolean isFind = false;
                    for (Book book : boList) {
                        if(book.getNickName().equals(key)){
                            book.showInfor();
                            isFind = true;
                                }
                    }
                    
                    if(!isFind){
                        System.out.println("Không có thông tin sách của tác giả");
                    }
                    break;
                

// lúc mình tạo 1 cuốn sách thì mình nhập tên r, nên khi k tìm đc. ta tạo ms thì 
phải làm s cho user k đc nhập tên tác giả 1 lần nx vì mình đã nhập tên tác giả 1 lần khi 
tạo sách r nên uers nhập tên lần 2 nx  là có 2 tác giả 1 tác giả k có j chỉ có tên còn lại đủ thì sai logic
vì thế lúc mình tạo mình nhập tên r nên mình dùng tên nhập sách để tạo tác giả ms lun
và mình có 1 phễu tạo 1 tác giả bằng nick name có trc r. nên mình làm thôi
                    if(!isFind){//nếu k tìm đc thì tạo ms tác giả
                        //tạo mới tạo giả
                        Author newAuthor = new Author(newBook.getNickName());
                        newAuthor.inputInfor();//nhập, name, yob
                        auList.add(newAuthor);
                    }
                    break;


public static void showMenu(){hàm show menu
        System.out.println("---Menu---");
        System.out.println("1.Thêm sách mới   | 2.Hiển thị danh sách các sách");
        System.out.println("3.Thêm tác giả mới| 4.Tìm sách theo nickname");
        System.out.println("5.Thoát");
    }


public static void initData(ArrayList<Author> auList,
                                ArrayList<Book> boList){bỏ cái mản
        auList.add(new Author("Ngô Kiến Huy", "Huy Quan Hoa", 1987));
        auList.add(new Author("Nguyễn Thùy Chi", "Chipu", 1994));
        auList.add(new Author("Lê Mười Điệp", "UncleTen", 1999));
        
        boList.add(new Book("Mãi mãi là xa lắm", "8-6-2023", "Huy Quan Hoa"));
        boList.add(new Book("Đừng làm mọi thứ phức tạp", "8-6-2023", "Chipu"));
        boList.add(new Book("Em cháy quá, phải dập thôi", "8-6-2023", "UncleTen"));
    }
hàm nhập vào cái mảng, hàm chs tt vs program đều phải static

*/
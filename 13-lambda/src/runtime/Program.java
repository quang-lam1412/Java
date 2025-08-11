
package runtime;
//trong 1 file java có thể có nhiều class
//nhưng chỉ có class trùng tên file(cái lúc mình đặt tên nruntime.Progamr giống v á, 
//đó gọi là tên file ) và phải được public
public class Program {
    public static void main(String[] args) {
        Human h1 = () -> {
                System.out.println("Ahihi");
            };//lambda
//        Human h2 = new Human() {
//            @Override
//            public void show() {
//                System.out.println("Ahihi");
//           }//annonymous
//        };
                
// interface thì có 2 cách để tạo ra obj 1 là dùng class trung giang để
//vá lỗ 2 là dùng annonymous để đổi tt mà viết annonymous thì nó dài nên
////ng ta dùng lambda để thay thế {
//                System.out.println("Ahihi");
//            }; này là lam đa
        h1.show();
        //demo
        Math m1 = (int a, int b)->{
            return a + b;
        };
        System.out.println(m1.add(2, 5));
        //shorthand
        Math m2 = (a, b)->(a + b);
        System.out.println(m2.add(2, 5));
    }
}
//lambda là gì? xuất hiện SE8
//nhiệm vụ lớn nhất của lambda là thay thế kỹ thuật anonymours 
//trong việc tạo object cho interface, và k dùng đc cho abs classvì
//trng abs thì có thể có nhiều method show1, show2.. nhưng ng ta dùng lambda thì k 
//có gọi tên hàm ra k có new cái cái mten method(k overide) vì k gọi tên hàm 
//nên nếu có quá nhiều hàm trng abs class thì k bt là cái method này nên báo lỗi vì 
//thế nên lambda k dùng cho abs class
//còn bên interface ng ta khuyên nên chỉ nên có 1 method vì interface thì ngta 
//thường dùng đến lambda để viết hơn là annonymous vì có nhiều method thì nó cxk gọi tên method
//ra thì nó cx k xát định đc method nào nên nó sẽ báo lỗi đó là lý do ngta sài khuyê interface 1 method thoi.
//ưu điểm: nhanh

//dataType tên của dataType = (argument-list)->{body}
//***lưu ý: nếu body chỉ có 1 dòng thì k cần return


//outer class
@FunctionalInterface// là nó nói interface này nên có 1 method thôi 
        //nếu có cái thứ 2 nó sẽ báo đỏ liền 
interface Human{
    public void show();
}

interface Math{
    public int add(int a, int b);
}

//lý thuyệt
//1. modifier có mấy loại ?
//2. default trong modifier là gì ?
//3. super là gì ?
//4. this là gì ?
//5. abstract method là gì ?
//là method không có body(không có code trong hàm)
//6.* abstract class là gì ?
//7. khác nhau giữa interface và abstract class ?
//8. ý nghĩa của kế thừa ?
//9. object con so với object cha như nào
//10.so sánh 2 object phải làm sao ?
//11. string pool là gì ?
//12. cho ví dụ thể hiện tính đa hình
//13. phân biệt override và overload đi
//14. cho biết đoạn code này đúng k "float a = 10.5;";
//15. default value của boolean là gì ?
//16. interface chuẩn là như thế nào ?
//17. lambda là gì, ý nghĩa ?
//18. extends khác gì với implement ?
//19. implement và implements khác gì nhau ?
//20. giải thích tại sao super lại là lệnh đầu tiên của cst?
//21. kể tên 4 thuộc tính của 1 ngôn ngữ oop ?
//22. kể xong rồi thì biết các thuộc tính trên đại diện là gì
//23. java là đơn hay đa kế thừa, có mấy loại kế thừa ?
//24. static là gì , giải thích đi ?
//25. final ở props, khác gì với final ở method, và final ở class?
//26. nếu con kế thừa cha và có override method của cha, và hàm riêng?
//  thì khi nó khai con new con, nó xài hàm nào
//  khai cha new cha xài hàm nào
//  khai cha new con xài đc hàm nào
//27. khác nhau giữa comparator  và comparable là gì ?
//28. tạo object bằng abstract class hay interface thì phải làm sao ?


//lý thuyết
//1. modifier có mấy loại ?
//access modifier và non - access Modifer

//2. default trong modifier là gì ?
//default thuộc bộ access Modifier
//prop mà default thì chỉ có những ng trng cùng package mới truy cập được

//3. super là gì ?
//new cha hoặc truy cập vào cùng nhớ của cha

//4. this là gì ?
//this ám chỉ object đc tạo từ class chứa this
//trng javaStript thí đc dịnh nghĩa khác
//this là object gọi method chứa this

//5. abstract method là gì ?
//method ko có body (methd chưa đc dịnh nghĩa)

//6. abstract class là gì ?
//abs class là class chứa abs method hoặc không
//nhưng 1 class bth mà chứa abs method => 100% là abs class


//7. khác nhau giữa interface và abstract class ?
//abstract class có props , method , abs method 
//interface không có props, chỉ có prop chung (static fianl)
// method chỉ có abs method
// method nếu có body thì là thì default hoặc static (xài chung)
// interface có lambda 
//anonymous dùng cho cả abs class và interface


//8. ý nghĩa của kế thừa ?
//1. giúp class con khôi phục trng thái ban đầu trc khi kế thừa cha
//2.những j người đi trc làm tốt rồi thì kế thừa và phát triển
// k làm lai, code ít hơn , trành trùng lặp

//9. object con so với object cha như nào
//obj con lớn hơn obj cha
//obj con = obj cha + code rieng của con
                    //(extend - prop riêng , override method , method riêng )

//10.so sánh 2 object phải làm sao ?
//== so sánh địa chỉ trừ khi có unboxing
//.equalTo và comparable(interface) dùng để so 2 object

//11. string pool là gì ?
// tạo String str = "ahihi " là String pool
// nếu String cùng giá trị thì 2 thằng cung trỏ một nàng
//=> giúp giảm thiểu bộ nhớ , kết hợp với việc String là immutable
//nên nếu anh A thay đổi thì anh B k bị thay đỏi

//12. cho ví dụ thể hiện tính đa hình
// override và overrload hàm cùng tên khác cách sài

//13. phân biệt override và overload đi
// override chỉ xuất hiện trong mối quan hệ cha cn kế thừa 
// khi mà con độ lại hàm của cha

// overload thì khi hàm cug tên khác parameter

//14. cho biết đoạn code này đúng k "float a = 10.5";
//sai! vì java ưu tiên double nên nó hiểu 10.5 là double nên k bỏ đc v
// chỉ cần 20.5f là đc

//15. default value của boolean là gì ?
//tát cả default value đều là 0, string là "", boolean là false

//16. interface chuẩn là như thế nào ?
//inter chuẩn chỉ hứa 1 method tại sao? để sài lambada

//17. lambda là gì, ý nghĩa ?
// xem lại bài ở trên

//18. extends khác gì với implement ?
//xem lại bài 12

//19. implement và implements khác gì nhau ?
//    implements là keyword để liên kết class với interface
//    implement: là hạnh động bổ sung code cho abs method

//20. giải thích tại sao super lại là lệnh đầu tiên của cst?
//new con = new cha + code riêng con
//nên muốn tạo con, phải tạo cha trước -> super ở đầu

//21. kể tên 4 thuộc tính của 1 ngôn ngữ oop ?
//đóng gói:
//kế thừa:
//đa hình:
//trừu tượng:

//22. kể xong rồi thì biết các thuộc tính trên đại diện là gì
//đóng gói: modifier
//kế thừa: extends
//đa hình: overload và override
//trừu tượng: abs method, abs class

//23. java là đơn hay đa kế thừa, có mấy loại kế thừa ?
//java là đơn kế thừa (extends)
//nhưng mà java cũng có đa kế thừa (implement interface)

//24. static là gì , giải thích đi ?
//static là : tỉnh
//k phân bản cho các bản thể(intance)

//25. final ở props, khác gì với final ở method, và final ở class?
//final class : k cho ai nhận cha
//final props: hằng số
//final method: kế thừa k đc override

//26. nếu con kế thừa cha và có override method của cha,
//và hàm riêng?
//  thì khi nó khai con new con, nó xài hàm nào
//      thì xài hàm con, override

//  khai cha new cha xài hàm nào
//      thì chỉ xài của cha

//  khai cha new con xài đc hàm nào
//      xài k đc hàm của riêng con, nhưng mà xài override


//27. khác nhau giữa comparator  và comparable là gì ?
//  comparator              comparable
//    compare               compareTo
//    k ảnh hưởng class     implements vào class 
//                  cách xài .sort
//  cho nhiều chiều sort    sort theo 1 chiều đã implement

//28. tạo object bằng abstract class hay interface thì phải làm sao ?
    //2 cách:
    //1. dùng class trung gian để implement các abs method
    //2. anonymous hoặc lambda(cho interface thôi)
//29. anonymous là gì em?
//  khi ta muốn tạo object từ abs class hay interface mà k muốn
//      thông qua class trung gian thì dùng anonymous

//30. List là gì?

//31. ArrayList và LinkedList cái nào có tốc độ truy xuất nhanh hơn?
//ArrayList
//---- cái nào có tốc độ thêm/xóa nhanh hơn
//LinkedList


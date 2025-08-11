//string
package runtime;

import java.util.StringTokenizer;

public class Program {
    public static void main(String[] args) {
        String lname = new String("Điệp");
        String tmp = lname;
        String fname = "Lê";//pool
        
        //String là immutable: bất cứ thao tác nào lên String
        //đều k làm thay đổi giá trị của String
        //mà sẽ tạo ra String chứa kết quả thao tác
        //lname.concat(fname);//vô nghĩa
        //vì String là Immutable nên lname chẳng thay đổi gì
        lname = lname.concat(fname);
        
        System.out.println("lname = " + lname);//ĐiệpLê
        System.out.println("tmp = " + tmp);//Điệp
        
        /*StringBuilder và StringBuffer*/
        //2 thằng này là String nhưng mutable
        
        StringBuilder lname1 = new StringBuilder("Điệp");
        StringBuilder tmp1 = lname1;
        StringBuilder fname1 =  new StringBuilder("Lê");
        lname1.append(fname1);
        
        System.out.println("lname1 " + lname1);//ĐiệpLê
        System.out.println("tmp1 = " + tmp1);//ĐiệpLê
        
        /*StringTokenizer - hash:băm - split*/
        String information = "SE13029|Điệp Đẹp Trai|2004|9.9";
        StringTokenizer st = new StringTokenizer(information, "|");
        //st là 1 cổ máy băm, nhận lệnh từ mình
        System.out.println(st.countTokens());//4
        System.out.println(st.hasMoreTokens());//true
        
        while(st.hasMoreTokens()){
            System.out.println(st.nextToken());
            //.nextToken() băm ra và return khúc đã băm
        }
        
        System.out.println(st.countTokens());//0
        System.out.println(st.hasMoreTokens());//false
        System.out.println(information);// chả bị j hết
        //checkStringMethod();
        playWithStringComparison();
    }
    //làm 1 cái hàm khác
    public static void checkStringMethod(){
        //Khi dùng method với String thì phải để ý return cái gì
        //vì đa phần method của String return ra String kết quả
        //cần phải hứng
        String str1 = "Điệp";
        String str2 = "Lê";
        
        str1 = str1.concat(str2).toLowerCase().toUpperCase();
        
        //Độ dài: length();
        //tìm chuỗi trong chuỗi
        str1 = "Điệp đẹp trai, tải giỏi, giỏi đủ hết";
        str2 = "đẹp";
        
        System.out.println(str1.indexOf(str2));//5
        System.out.println(str1.contains(str2));//true
        System.out.println(str1.charAt(9));//t
    }
    //làm 1 cái hàm khác
    public static void playWithStringComparison(){
        String s0 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        String s1 = "BÉ HỨA HỌC HÀNH CHĂM NGOAN";//pool
        String s2 = "BÉ HỨA HỌC HÀNH CHĂM NGOAN";//pool
        String s3 = "bé hứa học hành chăm ngoan";//pool
        String s4 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        String s5 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        
        System.out.println(s0 == s1); //false
        //so sánh object là so sánh địa chỉ
        //s1 và s2 khác nhau địa chỉ
        
        System.out.println(s1 == s2); //true
        //vẫn là so địa chỉ
        
        System.out.println(s2 == s3); //false
        
        System.out.println(s4 == s5); //false
        
        //vậy muốn so về giá trị
        //.equal()   .compareTo()
    }
}

//**Lưu ý, xem lại bài quản lý sinh viên bên C
//Ôn lại bài kế thừa, access modifier
//và  các bài wrapper, so sánh string

///string là 1 class, và string là bất biến vì nó k có setter nên t k thể thay đổi đc nó
//khi ta khởi tạo và nó có thể là private  


/*String
    String lname = new String("Điệp");
    String tmp = lname;
    String fname = "Lê";//pool
    2 cách tạo này khác nhau 1 cái dùng pool 1 cái dùng phễu
    
    String là immutable là: bất kỳ thao tác nào lên obj đều k làm 
    thay đổi giá trị của obj mà tạo ra 1 obj ms có kq của
    thao tác. Nó dịch tiếng việt gọi là bấtđộng bất biến VD
    
    lname.concat(fname);//k có j thay đổi cả hành động này k
    làm cho lname thay đổi. đọc code là lname hãy nối với fname đi
    Nhưng kq thì là lname nó k nối đâu, mà nó chế ra 1 thành 
    khác gọi là kq

    Đọc 3 dòng String trên 
đầu tiên thì lname và tmp là con trỏ ở vùng stack nó trỏ vào
heap vào obj có giá trị là "Điệp", này là 2 chàng trỏ 1 nàng
nàng này có bị j 2 anh bị hết. (String tất cả ngôn ngữ đều là immutable trừ C)
fname là con trỏ nó ở vùng Stack trỏ vào heap nhưng "Lê" này nó 
k nằm trng heap ,mà trng vùng nhớ heap nó sẽ có 1 vùng nhớ nữa
là pool thì "Lê" này nằm trng đó hay nói cách khác thì String fname = "Lê"
cách tạo này khác ở chỗ là nằm bên trng của của pool ra ngoài pool
thì là heap mà cái này thì ng ta k chú tâm lắm đâu. vàkêu lname mình dùng concat thì kêu
nối lại là thành "Điệp Lê", nhưng thật chất nó k có nối mà lname
nó chế ra 1 obj thành nx là "Điêp Lê" ms lun. nghĩa là trng dùng heap
có 3 obj "Lê", "Điệp", cái ms là "Điệp Lê" mà lname ms tạo ra
mà cái obj "Điệp Lê" mình k hứng k có sợi dây liên kết vs stack
nên nó mất và in ra lname thì vẫn là"Điệp". => lname.concat(fname); thàng này
đng lưu obj ms tạo ra cần sợi đây liên kết nên mình viết vầy: lname = lname.concat(fname);
là mình lưu obj đó vào lname lun và giờ thằng lname nó k có trỏ
đến "Điệp" nx mà nó trỏ đến obj ms tạo ra là"Điệp Lê"(cắt mất bên"Điệp")
nhưng thằng tmp nó k thay đổi vì ban đầu nó vs lname trỏ chung 
1 obj , nhưn giờ mình đã chuyển lname qua bên obj ms là"Điệp Lê",
nhưng tmp thì mình k chuyeemr nên khi mình in ra tmp chỉ kq là"Điệp" thôi.
***LƯU Ýchuỗi thì nó là immutable là những thao tác(cắt, nối, ghép j đó) trên obj thì nó k
thay đổi mà tạo ra cái obj ms(là kq) nếu k hứng nó sẽ mất. Còn mảng nó là mutable
nó có khả nằng thay đổi chính nó , nghĩa là nó k tạo obj ms chứa kq
mà nó thay đổi chính nó để giống kq, nên mình k cần hứng thì nó vẫn k mất.

    System.out.println("lname = " + lname);//ĐiệpLê.

javaoop nó lạ lắm biết mình k quen lắm nên nó tạo ra 2 thằng nx là
StringBuilder và StringBuffer 2 này là String những nó là mutable 
và StringBuilder nó k có pool
    Syntax:
    StringBuilder lname1 = new StringBuilder("Điệp");
    StringBuilder tmp1 = lname1;
    StringBuilder fname1 =  new StringBuilder("Lê");
    lname1.append(fname1);=> append nghĩa là nối.

    kq name1 và tmp1  là"Điệp Lê".vì cái này là String nhưng nó là mutable nên nó thay đổi
    trực tiếp trên obj lun, mà cái này 2 chàng trỏ 1 nàng nên nag thay đổi thì 2 chàng ảnh hưởng.

StringTokenizer - hash:băm - split
    String information = "SE13029|Điệp Đẹp Trai|2004|9.9";
    
    StringTokenizer: thằng nó nó băm ra cho mình nhưng nó k băm hết 1 lần
    mà mình gọi nó băm nó băm 1 khúc r nó nghĩ thôi VD: trên
    nó băm tới "SE13029" là nó nghĩ gọi nx nó băm nx v á.nó nghe lệnh mình
    nó có vài cái hàm như nextToken,hasMoreTokens,countTokens
SYNTAX:StringTokenizer st = new StringTokenizer(information, "|");
gõ StringToken ctrl cách. st mình nó nó chặt là chặt 
    gọi nó ra      đặt tên,new cái ms       ,tên chuỗi, ký tự mún băm
    st.countTokens: này nó cho mình bt đoạn chuỗi trên có băm đc 4 khúc
    st.hasMoreTokens: này nó t|f, còn chặt đc k còn true k false.
    st.nextToken:vừa chạt vừa return khúc đã chặt và lấy khúc
    đã chặt in ra màn hình

    while(st.hasMoreTokens()){
            System.out.println(st.nextToken());
            //.nextToken() băm ra và return khúc đã băm
        }
    đọc là khi mà còn chặt đc thì chặt và in ra màn hình quay lại hỏi tiếp như v
    đến khi k còn chặt đc nx thì thôi.

    khi chặt xng
    System.out.println(st.countTokens());//0
    System.out.println(st.hasMoreTokens());//false
    System.out.println(information);// chả bị j hết, vì cái này là immutable
cái việc k bị ảnh hưởng j (immutable) là để bảo toàn dữ liệu k bị ảnh hưởng

    public static void checkStringMethod()//static vì hàm này chs trực tiếp
    với main thì mình cần static
    khi đùng method vs string nên để ý return vif string là immutable
    trả kết quả ta hứng k thì mất.
    String str1 = "Điệp"; pool, inmutable
    String str2 = "Lê"; pool , inmutable
    str1 = str1.concat(str2).toLowerCase().toUpperCase();
    mỗi lần mình hứng lưu xng là mình đc 1 obj mà obj thì mình chấm
    đc để thêm thuộc tính(nối, cắt, j đó). mà khi chấm thì tạo 1 obj ms nx
    v cho nên mình cứ chấm vô hạng cx đc.

    str1 = "Điệp đẹp trai, tải giỏi, giỏi đủ hết";
        str2 = "đẹp";
        
        System.out.println(str1.indexOf(str2));//5 đếm từ 0
        System.out.println(str1.contains(str2));//true
        System.out.println(str1.charAt(9));//t
    indexOf(str2): nghĩa là cái chuỗi str2 nếu có nằm trng str r 1 nó nằm ở đâu
    contains(str2): là xem cái str2 có tồn tại k có thì true mà k thì false
    charAt(9): lấy ra ký tự ở vị trí số 9 trng chuỗi
    pool là 1 obj nhé.

    String s0 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        String s1 = "BÉ HỨA HỌC HÀNH CHĂM NGOAN";//pool
        String s2 = "BÉ HỨA HỌC HÀNH CHĂM NGOAN";//pool
        String s3 = "bé hứa học hành chăm ngoan";//pool
        String s4 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        String s5 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        
        System.out.println(s0 == s1); //false
        //so sánh object là so sánh địa chỉ
        //s1 và s2 khác nhau địa chỉ
        
        System.out.println(s1 == s2); //true
        //2 này cx là obj nó cx so địa chỉ sư khác biệt pool và string nè
        khi khai báo dưới dạng pool thì trng vùng nhớ nếu pool nếu 
        2 thằng nó giá trị giống nhau thì pool nó k tạo obj ms hay tạo ra 2 thằng
        2 obj mà nếu đều là pool mà giá trị giống thì nó cho 2 thẳng 
        trỏ chung 1 giá trị lun. nghĩa là luc này s1,s2 cx trỏ 1 obj(2 chàng trỏ 1 nàng)
        này để tiết kiệm 

        
        System.out.println(s2 == s3); //false
        //cx pool, khác giá trị
        System.out.println(s4 == s5); //false
        //so địa chỉ
        //vậy muốn so về giá trị
        //.equal()   .compareTo() 

String là obj, so sánh string luôn là so sánh địa chỉ muốn so sánh giá trị của string 
dùng equal(), compareTo().


*/









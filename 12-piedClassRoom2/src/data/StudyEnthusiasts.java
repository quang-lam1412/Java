
package data;
/*
StudyEnthusiasts: Những người đam mê học tập

Nếu bác thợ săn đi học mà k nhìn con ngựa, chỉ tập trung vào việc học
    dù bụng đói cũng k dám mất trung-> bác mê học hơn bửa tối
        đích thị bác thợ săn là 1 thành viên của StudyEnthusiasts

Nếu con ngựa nó đi học mà nó biết có bác thợ săn, nó vẫn học bình thường
    nó vẫn có gắng tiếp thu, tập trung cao độ
    -> mê học hơn mạng sống của mình
        đích thị con ngựa là 1 thành viên của StudyEnthusiasts

cái hội StudyEnthusiasts này chứa rất nhiều thành viên, ai cũng vào đc
chỉ cần ham học hơn tất cả là đc, k quan tâm đến sự khác biệt giống loài
chỉ cần bạn ham học là oke, còn học như nào thì k quan tâm

Interface: là 1 class chỉ quan tâm đến method, không quan tâm props
    nếu có rốp thì sẽ là của chung, có method thì đều là abs method, hoặc của chung lun
ai vào đây cũng ham học, học như nào kệ mày

*/
public interface StudyEnthusiasts {
    //ai có thể tham gia hội này ? ai cũng đc nhưng phải ham học
    //nếu ai cũng được -> k quan tâm đến props có giống nhau k
    //-> trong interface k có props
    //nếu có props thì sao ? có thì nó tự hiểu là đồ sài chung
    //interface k dùng đẻ đúc đồi tượng
    int QUAT = 120;
    //int QUAT = 120;,nếu viết vậy trng class bth thì no hiểu là mỗi thằngđều ó 1 quat
    //nhưng trng interface thì tất cả các thằng đều sà chung
    //int QUAT = 120; này đc hiểu ,public static final int QUAT = 120;, và cái này phải có giá trị
    //vì k có props, hoặc props lun có giá trị-> k có cái ngăn nào rót giá trị hết
    //-> k cần phễu(constructor)
    //-> k cần getter và setter
    
    //method trong interface đều là abs method
    //nếu hàm k phải abs thì phải default hoặc static
    //vì ta k thể áp đặt ng khác đc nên methods để abs ví dụ ta thích hc t.a mà vào đây cứ bị ép 
    //ns kiểu nhật thì k đc, và interface k cần viết abs vì nó sẽ tự hiểu
    public double studyHard();
    public void showProfile();
//    public static void show(){// đồ sài chung
//        System.out.println("hihi");
//    }
//    default void show1(){// đồ sài chung
//        System.out.println("hihi");
//    } 
//có thể viết theo 2 kiêu này nhưng k nên

}
// 1 interface chuẩn sẽ chỉ có 1 method mà thôi để phục vụ cho lambda(ddiejp), cái là ngta thường sài, tùy ng thiết kế
//nhưng trong interface thì k nhất thiết phải 1 method(thầy ngữ ns).
//dù tạo k đc tạo countructor nhưng mà interface vẫn có 1 cái phễu rỗng nhưng k tạo 
//đc đối tượng.
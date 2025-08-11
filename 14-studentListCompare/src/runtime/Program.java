//có hàm sắp xếp
package runtime;
//1.so sánh 2 object thì dùng cái gì ?
// ==: so về địa chỉ(trừ khi auto-unboxing: nó ms so về giá trị)
//equalTo compareTo:phù hợp vs wrapper class 2 cn số nằm trong hộp, String k phù hợp vs obj
//ví dụ như so 2 cn người ta phải thông qua cơ chế là comparator(trọng tài),comparable tính đố kỵ và nay
//ta sẽ hc về 2 cái này comparator(trọng tài),comparable tính đố kỵ 

import data.StudentV1;
import data.StudentV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// .equalTo và .compareTo (Wrapper class và String)
// comparator, comparable mới là so obj

public class Program {
    public static void main(String[] args) {
        //sortV1();//gọi hàm
        sortV2();
    }
    
    public static void sortV1(){
        //sortV1 là hàm dùng để demo việc so sánh dùng comparator
        //sortV1 mình mình sẽ sort danh sách sinh vien bth,
        //băng cách dùng comparator (anh trọng tài)
        //tạo danh sách sinh viên
      //kiểu dữ liệu mảng|loại dữ liệu mún lưu| tên mảng = new: là tạo mảng ms 
        ArrayList<StudentV1> stuList = new ArrayList<>();
        stuList.add(new StudentV1("SE0001", "Lê", "An", 8.2));
        stuList.add(new StudentV1("SE0003", "Nguyễn", "Bình", 7));
        stuList.add(new StudentV1("SE0002", "Lý", "Dũng", 9));
        stuList.add(new StudentV1("SE0005", "Trần", "Cường", 5));
        stuList.add(new StudentV1("SE0004", "Võ", "Em", 9.9));
        
        //giờ muốn sort, mình có thể dùng comparator
        //comparator:
        //  c1: là 1 anh trọng tài có nhiệm vụ so sánh 2 đối tượng
        //          dựa trên 1 tiêu chí nào đó
        
        //  c2: comparator là 1 interface có 1 abs method tên compare
        //      nếu tạo 1 anh trọng tài ta cần bổ sung code cho compare 
        //nói cách khác dạy anh trọng tài cách so sánh
        //một tạo 1 class trung gian hai làdùng kỹ thuật anonymous và implemnt cho compare
        
        //cách 1: tạo comparetor trước rồi dùng ảnh để sánh
      //kiểu dữ liệu ss|tên = tạo ms 1 comparator <tuy biến so cái j bỏ vô>
        Comparator ordById = new Comparator<StudentV1>() {
            @Override
            public int compare(StudentV1 t1, StudentV1 t2) {
                //nếu t1 so sánh vs t2 lớn hơn 0 thì return 1 k thì -1
                if(t1.getId().compareTo(t2.getId()) > 0){
                    return 1;
                }else{
                    return -1;
                }
            }
        };
        //xài Collections.sort(đưa danh sách,đưa anh trọng tài
        Collections.sort(stuList, ordById);
        //in
        for (StudentV1 item : stuList) {
            item.showInfor();
        }
        
        //Cách 2: shorthand
        
        //xài
        Collections.sort(stuList, new Comparator<StudentV1>() {
            @Override
            public int compare(StudentV1 t1, StudentV1 t2) {
                if(t1.getId().compareTo(t2.getId()) > 0){
                    return 1;
                }else{
                    return -1;
                }
            }
        });
        //in
        for (StudentV1 item : stuList) {
            item.showInfor();
        }
        
    } 
    public static void sortV2(){
        //         đổi thành v2
        ArrayList<StudentV2> stuList = new ArrayList<>();
        stuList.add(new StudentV2("SE0001", "Lê", "An", 8.2));
        stuList.add(new StudentV2("SE0003", "Nguyễn", "Bình", 7));
        stuList.add(new StudentV2("SE0002", "Lý", "Dũng", 9));
        stuList.add(new StudentV2("SE0005", "Trần", "Cường", 5));
        stuList.add(new StudentV2("SE0004", "Võ", "Em", 9.9));
        //
        Collections.sort(stuList);
        //
        for (StudentV2 item : stuList) {
            item.showInfor();
        }
    }
}
/*
comparable: này thì nó sẽ chính cứng trên class k gỡ ra đc
comparator: đc khuyên sài vì mình có thể dễ dàng sắp sắp và tác động trức tiếp 
lên class mình
*/









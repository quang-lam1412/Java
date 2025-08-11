//có sài mấy collection
package runtime;

import data.Person;
import data.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        //ArrayList: mảng co giản
        ArrayList<Student> studentList = new ArrayList<>();
        //studentList là mảng chứa các sinh viên được tạo bằng arrayList
        Scanner sc = new Scanner(System.in);
        int choose; // lưu lựa chọn của người dùng
        do{
            showMenu();
            //getChoose
            System.out.println("Vui lòng nhập lựa chọn: ");
            choose = Integer.parseInt(sc.nextLine());//
            //thực thi chức năng tương ứng
            switch(choose){
                case 1:{
                    Student newStudent = new Student();
                    newStudent.inputInfor();
                    
                    studentList.add(newStudent);
                    break;
                }
                case 2:{
                    for (Student item : studentList) {
                        item.showInfor();
                    }
                    break;
                }
                case 3:{
                    //tìm điểm cao|thấp nhất
                    //giả định
                    float max = studentList.get(0).getGpa();
                    float min = studentList.get(0).getGpa();
                    //tìm max min
                    for (Student item : studentList) {
                        if(item.getGpa() > max){
                            max = item.getGpa();
                        }
                        if(item.getGpa() < min){
                            min = item.getGpa();
                        }
                    }
                    //in ra
                    System.out.println("DSSV điểm cao nhất");
                    for (Student item : studentList) {
                        if(item.getGpa() == max){
                            item.showInfor();
                        }
                    }
                    
                    System.out.println("DSSV điểm thấp nhất");
                    for (Student item : studentList) {
                        if(item.getGpa() == min){
                            item.showInfor();
                        }
                    }
                    
                    break;
                }
                case 4:{
                    System.out.println("Nhập mã sinh viên cần tìm: ");
                    String key = sc.nextLine();
                    boolean isFind = false;
                    for (Student item : studentList) {
                        if(item.getId().equals(key)){
                            item.showInfor();
                            isFind = true;
                        }
                    }
                    if(!isFind){
                        System.out.println("Không có sinh viên đó!!!");
                    }
                    break;
                }
                case 5:{
                    Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {
                            if(t1.getName().compareTo(t2.getName()) > 0){
                                return 1;
                            }
                            return -1;
                        }
                    });
                    //in kết quả
                    for (Student student : studentList) {
                        student.showInfor();
                    }
                    break;
                }
                case 6:{
                    //sort studentList theo điểm
                    Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {
                            if(t1.getGpa() > t2.getGpa()){
                                return 1;
                            }
                            return -1;
                        }
                    });
                    
                    Collections.reverse(studentList);
                    
                    //in kết quả
                    for (Student student : studentList) {
                        if(student.hasScholarship()){
                            student.showInfor();
                        }
                    }
                    break;
                }
                case 7:{
                    System.out.println("Hẹn gặp lại");
                    break;
                }
                default:{
                    System.out.println("Lựa chọn không hợp lệ !!!");
                    break;
                }
            }
        }while(choose != 7);
    }
    
    //
    public static void showMenu(){
        System.out.println("1.thêm sinh viên mới vào danh sách   2.show danh sách sinh viên");
        System.out.println("3.In ra sinh viên cao|thấp điểm nhất 4.tìm kiếm theo mã sinh viên");
        System.out.println("5.Sắp xếp danh sách theo tên asc     6.in ra danh sách sinh viên có học bổng desc");
        System.out.println("7.quit");
    }
}
/*
Scanner sc = new Scanner(System.in); 
    này nó giúp mình nhập 
sc.nextLine 
    này giúp nhập chuỗi
sc.nextInt
    nhập số nguyên

//ArrayList: mảng co giản nên k cần quan tâm size
        ArrayList<Student> studentList = new ArrayList<>();
        //studentList là mảng chứa các sinh viên được tạo băng ArrayList

int choose: lưu lựa chọn ng dùng
do 
showmenu
Scanner nhập

public static void showMenu():hàm chs trực tiếp vs main thì phải có static
choose = Integer.parseInt(sc.nextLine());
nhập k có Integer.parseInt thì rất nguy hiểm dễ bị trôi lệnh,
nên phải dùng Wrapper.parse + nextLine();syntax
kiễu dữ liệu.parsekieeux dữ liệu(sc.nextLine());

case 1:{
                    Student newStudent = new Student();tạo sinh viên bằng phễu rỗng
                    newStudent.inputInfor(); để ng nhập giá trị
                    
                    studentList.add(newStudent);bỏ thằng student ms tạo vào mảng 
                    break;

case2
             gọi pt tr mảng là item, danh mảng
for (Student item : studentList) { for này chạy hết mảng
                        item.showInfor();lấy từng thằng in ra
                    }
                    break;

case 3:{
                    //tìm điểm cao|thấp nhất
                    //giả định
                    float max = studentList.get(0).getGpa();-> get(0) sinh viên ở vị trí thứ 0, đọc là lấy điểm thằng ơ vị trí thứ 0 trng mảng cho nso là lớn nhất 

                    float min = studentList.get(0).getGpa();
                    //tìm max min
                    for (Student item : studentList) {
                        if(item.getGpa() > max){
                            max = item.getGpa();
                        }
                        if(item.getGpa() < min){
                            min = item.getGpa();
                        }
                    }
                    //in ra
                    System.out.println("DSSV điểm cao nhất");
                    for (Student item : studentList) {
                        if(item.getGpa() == max){
                            item.showInfor();
                        }
                    }
                    
                    System.out.println("DSSV điểm thấp nhất");
                    for (Student item : studentList) {
                        if(item.getGpa() == min){
                            item.showInfor();
                        }
                    }
                    
                    break;

case 4:{
                    System.out.println("Nhập mã sinh viên cần tìm: ");
                    String key = sc.nextLine();lưu ng ta nhập
                    boolean isFind = false;ban đầu giả định mình k tìm đc
                    for (Student item : studentList) {chạy hết mảng gọi mỗi pt trng mảng gọi là item
                        if(item.getId().equals(key)){
                            item.showInfor();
                            isFind = true;
                        }
                    }
                    if(!isFind){
                        System.out.println("Không có sinh viên đó!!!");
                    }
                    break;


này mình so sánh thì mình so sánh về tên mà tên là môt cái chuỗi nên mình phải dùng 
equals(bằng hay k bằng) or compareTo(lớn , bé , bằng), mà mình cần lớn hơn hay bé hơn nên dùng compare 
  
Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {khi so sánh ten sv t1 và t2
                            if(t1.getName().compareTo(t2.getName()) > 0){ khi so sánh ten sv t1 lớn hơn tên sv t2 
                                return 1;-> return 1 ns t1 lớn hơn
                            }
                            return -1;k thì return -1 là t1 bé hơn t2
                            và khi tới đây nó sắp xếp xng r
                        }
                    });
                    //in kết quả
                    for (Student student : studentList) {
                        student.showInfor();
                    }
                    break;
                }
arrayList nó là cn của collection mà collection có vài bộ đồ chs  nên arrayList có thể sài 
đc và hàm sort nằm trng đó và hàm sort này có 2 hàm, nó là override giống tên mà khác paramete

sort đâuù tiên nhận vào 1 cái mảng và nhận vào cái mảng này nó tên là comparable(là mảng này so sánh vs ng khác 
có tính đố kị nghĩa là nếu như tạo ra 1 đối tượng mình tạo ra nó sẽ có tính đố kỵ thì vào hàm sort này nó se tự 
sắp xếp mà hôm qa mình k có lắp cái tính đố kỵ vào đối tượng mình tạo v cho nên giờ mình k có lắp vào hàm sort đầu tiên đc
dù lắp nó cx k có sắp sếp, 

sort thứ hai nhận vào một mảng(danh sách này k có tính đố kỵ) và comparator này nó sẽ đứng ra để sắp cái danh sách đó

và này có tên là anh trọng tài. hôm nay mình sẽ dùng hàm thứ 2 có comparator do mình chưa lắp tính đố kỵ vào đối tượng bữa sau làm
giờ mình chưa có nên tạo bằng cách new Comparator r crlt cách, sau đó đưa cái cn chuột vào 
trc cái ngoặc nhọn crlt cách, và khi tạo ta thấy cái cái hàm này nó là anonymous do đúc trọng tài từ cái khuôn bị thủng
vì v ta phải dạy a trọng tài cái so sánh

//sort studentList theo điểm
                    Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {
                            if(t1.getGpa() > t2.getGpa()){
                                return 1;
                            }
                            return -1;
                        }
                    });
                    
                    Collections.reverse(studentList);
                    
                    //in kết quả
                    for (Student student : studentList) {
                        if(student.hasScholarship()){
                            student.showInfor();
                        }
                    }
                    break;
                }

chưa có tính đố kỵ nên dùng cái 2 
Collections.reverse(studentList); -> reverse này để đỏa ngược laijmaf cái này đảo lại thì có cách 2 là 
đảo đấu lại nx1


*/


package runtime;

import data.Herbivore;
import data.Horse;
import data.Hunter;
import data.Monkey;
import data.StudyEnthusiasts;
import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
        Monkey m1 = new Monkey("Rafiki", 1998, 2.1);//tạo lại các cn khỉ
        Monkey m2 = new Monkey("Abu", 1994, 1.2);
        Horse h1 = new Horse("Rarity", 2015, 9, "none");
        Herbivore h2 = new Horse("Roach", 2017, 120, "Grey");
        Hunter hun1 = new Hunter("Thợ săn vượn", 1999, 65, "Nỏ");
        
        //tạo ra mảng lưu những người mê học tập
        ArrayList<StudyEnthusiasts> stuList = new ArrayList<>();
      //kiểu dữ liệu mảng|thứ mảng nhận vào(ham hc)|tên mảng = là tạo mảng
      //k nhét m1 đc vì khỉ k tham gia câu lạc bô nghĩa là nó k có implement interface
      //h2 k nhét đc vì thật chất thì h2 nó tên là herbivore mà herbivore thì k có implement interface
      //nhưng nó đc tạo từ cái khuôn con ngựa mà ngựa thì có implement interface, tên thì herbivo
      //body thì ngựa nên t mún h2 vô thì ép kiểu nó thì ngựa là ok 
        stuList.add(h1);
        stuList.add((Horse)h2);//Drift ép kiểu
        stuList.add(hun1);
        
        //lớp học bạn mới, tuy lạ mà quen, đó là lười(SLOTH)
        //vì nó chính là con kín mít
        //1.tạo class Sloth và impl StudyEn, dùng class Sloth tạo ra con
        //      lười ham học này [oke - not good]
        //      nếu làm vậy con lười nào cũng ham học - vô lý
        
        //2.dùng anonymours cho interface luôn
        //      tránh việc ảnh hướng đến loài Sloth
        
        StudyEnthusiasts xxx = new StudyEnthusiasts() {
        
            @Override
            public double studyHard() {
                return 80 * 1.5;
            }

            @Override
            public void showProfile() {
                String str = String.format("Sloth |%-15s|%4d|%6.2f|%6.2f",
                        "Flash", 2019, 12.7f, studyHard());//12f nhớ double phải ép kiểu có chữ f
                System.out.println(str);
            }
        }; 
        stuList.add(xxx);
        
        //in
        for (StudyEnthusiasts item : stuList) {
            item.showProfile();
        }
        
    }
}
/*

*/

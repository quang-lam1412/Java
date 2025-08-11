
package runtime;

import data.Herbivore;
import data.Horse;
import data.Hunter;
import data.Monkey;
import java.util.ArrayList;

/*
    Mình có nhiệm vụ mới là phải phổ cập kiến thức cho muôn loài
mà đánh trọng tâm vào vùng hoang dã
ngày đầu tiên mình mở lớp, mình gặp rất nhiều những con vật dể thương
ngựa, khỉ
*/
public class Program {
    public static void main(String[] args) {
        Monkey m1 = new Monkey("Rafiki", 1998, 2.1);
        Monkey m2 = new Monkey("Abu", 1994, 3.0);
        Horse h1 = new Horse("Rarity", 2015, 120, "none");
        Herbivore h2 = new Horse("Roach", 2019, 170, "Grey");
    
        //nói một tí về mảng
//        Herbivore stuList[] = {m1,m2,h1,h2};//mảng primitive

//        Herbivore stuList[]= new Herbivore[4];
//        stuList[0] = m1;

        ArrayList<Herbivore> stuList = new ArrayList<>();
        //generic
        stuList.add(m1);        
        stuList.add(m2);
        stuList.add(h1);
        stuList.add(h2);
//        for (Herbivore item : stuList) {
//            item.showLearningOutcomes();
//        }
        //một học sinh lạ bước vào lớp
        //thằng này nhỏ thôi, trời lạnh
        //nên nó mặc đồ kính mít
        //k biết nó là con gì, thấy nó ăn lá cây
        //kết luận nó là Herbivore, cụ thể là con gì thì k biết
        
        Herbivore xxx = new Herbivore("Con kính mít", 2023, 10) {
            @Override
            public double study() {
                return 80;
            }
            
            @Override
            public void showLearningOutcomes() {
                String str = String.format("XXX   |%-15s|%4d|%6.2f|%6.2f",
                        name, yob, weight, study());
                System.out.println(str);
            }
        };
        stuList.add(xxx);
        
        //lớp học ngày càng đông muôn thú, thì 1 thành viên mới đến nữa
        //đó là bác thợ săn
        //bác đến vì đam mê học, nhưng k quên bữa ăn tối nay
        
        Hunter hun1 = new Hunter("Thợ săn vượn", 1999, 70, "Nỏ");
        Hunter hun2 = new Hunter("Mắt diều hâu", 2019, 70, "Cung");
        
        hun1.showLearningOutcomes();
        //anh k thể nhét hun1 vào stuList
        //vì stuList là mảng chứa Herbivore
        //hunter k thể là herbivore
    }
}

//muốn hunter và khỉ, ngựa về cùng 1 nhà, thì mình phải viện lý do
//vd: khỉ và ngựa muốn về 1 nhà, mình viện lý do về 
//              mặt sinh học-> class cha -> quy về 1 nhà

//vd: Hunter và ngựa muốn về 1 nhà thì phải viện lý do tiếp
//      nhưng mà k giống nhau về mặt sinh -> không thể tìm class Cha
//      vậy ta lấy lý do chung đam mê -> quy về cùng 1 clb
//          clb: interface
/*
Monkey m1 = new Monkey("Rafiki", 1998, 2.1);
        Monkey m2 = new Monkey("Abu", 1994, 3.0);//tạo 1 cn khỉ
        Horse h1 = new Horse("Rarity", 2015, 120, "none");
        Herbivore h2 = new Horse("Roach", 2019, 170, "Grey");//tạo 1 cn động vật ăn cỏ bằng khuôn cn ngựa
    
        //nói một tí về mảng
//        Herbivore stuList[] = {m1,m2,h1,h2};//mảng primitive, k co gian đc
//        Herbivore stuList[]= new Herbivore[4];
//        stuList[0] = m1;

ArrayList<Herbivore> stuList = new ArrayList<>();
tạo 1 cái mảng này nghĩa là nếu bỏ j trng dấu ngoạc nhọn <>, thì nó chỉ lưu cái đó thôi
ta bỏ vô cn khỉ thì nó chỉ lưu, khỉ j cx đc nhưng k thể bỏ động vật ăn cỏ vô vì chưa chắc đông 
vật ăn cỏ nó đâ là cn khỉ, nếu k bỏ vô ngoặc nhọn j hết thì mình muốn bỏ vô cái j nó cx nhận đc

        //generic
        stuList.add(m1);bỏ m1 vào trng mảng       
        stuList.add(m2);
        stuList.add(h1);
        stuList.add(h2);
//        for (Herbivore item : stuList) {
//            item.showLearningOutcomes();
//        }chạy mảng và in nó ra, in cả sức hc nó nx  
        //một học sinh lạ bước vào lớp
        //thằng này nhỏ thôi, trời lạnh
        //nên nó mặc đồ kính mít
        //k biết nó là con gì, thấy nó ăn lá cây
        //kết luận nó là Herbivore, cụ thể là con gì thì k biết
        

        mún tạo 1 obj từ 1 asbtract class thì có 2 hướng làm1 taoj1 class trung gian
        2 thì ta dùng anonymous tạo từ khuông tự khuôn và ta phải vừa đổ giá trị và vừa
        vá khuôn bị khủng
        Herbivore xxx = new Herbivore("Con kính mít", 2023, 10) {
            @Override
            public double study() {
                return 80;
            }
            
            @Override
            public void showLearningOutcomes() {
                String str = String.format("XXX   |%-15s|%4d|%6.2f|%6.2f",
                        name, yob, weight, study());
                System.out.println(str);
            }
        };
        stuList.add(xxx);

        Hunter hun1 = new Hunter("Thợ săn vượn", 1999, 70, "Nỏ");
        Hunter hun2 = new Hunter("Mắt diều hâu", 2019, 70, "Cung");
        
        hun1.showLearningOutcomes();
//vì stuList là mảng chứa Herbivore
        //hunter k thể là herbivore
        //anh k thể nhét hun1 vào stuList, vì phải giống nhau thì ms cho chung đc mà bác thợ săn k có giống nên
k đc, ta phải có cớ giống nhau, ngoài ham hc ra thì k có cái nào chung mà mún nó chung 1 nhà chung 1 cha thì nó phải giống nhau về mặt sinh
hc thì s đc, mà nếu nó có đam mê vs nhau thì sao. ví dụ đua xe vs nhau ra đc ng gặp có đam mê, thì ng ta đua k cần chung j cả.
chung 1 nhà thì giống nhau về mặc sinh hc. nếu k đc thì chung một câu lạc bộ, có đam mê thôi k cần chung về mặt sinh hc
trng hợp này nó chung đam mê là showLearningOutcomes. khi ta có 2 đối tượng mún đưa về chung 1 mảng thì 1 là chung về mặt sinh hc(props,..) 
2 chung câu lạc bộ, đam mê (chung method) này là interface 

        
*/







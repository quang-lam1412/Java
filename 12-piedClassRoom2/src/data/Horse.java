//cái này khó nè
package data;
//khi mà Horse kế thứa Herbivore
//nó sẽ lấy lại những gì mà đã đưa cha giữ

import java.util.Random;
//giả định: là tất cả con ngựa trên đời này đều ham học
//extends (mở rộng - props riêng, method riêng, override method-implements)
//implements(bổ sung code mà thôi,vá lỗ thủng mà clb đưa  thôi)class chs vs interface thì gọi implements
//implements:tiếp nhận nhiệm vụ vá lỗi
//implement: hành động vá lỗi 


//bao gồm:name, yob, weight, method toString
//ngoài ra còn có 2 lỗ thủng: study, showLearningOutcomes
public class Horse extends Herbivore implements StudyEnthusiasts{
    //liệt kê các thuộc tính mà con có cha k có
    private String colorSaddle; //màu yên ngựa
    //con ngựa vừa học vừa hí nên là nó học kém
    public static final double RECEPTIVE = 30;//30%
    //constructor
    public Horse(String name, int yob, double weight, String colorSaddle) {
        super(name, yob, weight);
        this.colorSaddle = colorSaddle;
    }//super: new cha : new Herbivore
    
    //getter
    public String getColorSaddle() {
        return colorSaddle;
    }
    //method

    @Override
    public double study() {
        return new Random().nextDouble()*RECEPTIVE;
    }

    @Override
    public void showLearningOutcomes() {
        String str = String.format("Horse |%-15s|%4d|%6.2f|%6.2f|%s",
                        name, yob, weight, study(),  colorSaddle);
        System.out.println(str);
    }

    @Override//vá hàm của interface
    public double studyHard() {
        return study() * 1.5;
    }

    @Override//vá hàm của interface
    public void showProfile() {
        String str = String.format("Horse |%-15s|%4d|%6.2f|%6.2f|%s",
                        name, yob, weight, studyHard(),  colorSaddle);
        System.out.println(str);
    }
}

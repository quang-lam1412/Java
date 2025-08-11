package data;
//khi mà Horse kế thứa Herbivore
//nó sẽ lấy lại những gì mà đã đưa cha giữ

import java.util.Random;


//bao gồm:name, yob, weight, method toString
//ngoài ra còn có 2 lỗ thủng: study, showLearningOutcomes
public class Horse extends Herbivore{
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
}
/*
package data;
//khi mà Horse kế thứa Herbivore
//nó sẽ lấy lại những gì mà đã đưa cha giữ

import java.util.Random;


//bao gồm:name, yob, weight, method toString
//ngoài ra còn có 2 lỗ thủng: study, showLearningOutcomes
public class Horse extends Herbivore{
    //liệt kê các thuộc tính mà con có cha k có
    private String colorSaddle; //màu yên ngựa, thuộc tính riêng
    //con ngựa vừa học vừa hí nên là nó học kém
    public static final double RECEPTIVE = 30;//30%,//final k sửa đc, static của khuôn sài chung
    //constructor
    public Horse(String name, int yob, double weight, String colorSaddle){//đặt cái name.. ở đầu cho giống cha
        super(name, yob, weight);
        this.colorSaddle = colorSaddle;
    }//super: new cha : new Herbivore, và super k nằm dưới this đc vì phải có cha ms có cn đc
    cn gồm code của cha+code riêng của cn 
và tới đây code nó sẽ báo lỗi implement all abstract method: một là vá tất cả những lỗ thủng của cha
make class horse abstract: hai là class này sẽ biến thành class abtract. mình chọn vá

    
    //getter chỉ cần getColorSaddle thôi k cho RECEPTIVE vì nó public r
    public String getColorSaddle() {
        return colorSaddle;
    }
    //method

    @Override
    public double study() { ngựa thì sức hc k qa 30 nhưng k phải cn nào cx 30 
nên mình k để số cứng vào đc mà sài random, nhưng k đc vượt qa 30
        //sin Tax:  Random rd = new Random()
        return new Random().nextDouble()*RECEPTIVE;
    }          gọi hàm ra.| random ra số thực* là k qa 30 vì RECEPTIVE là 30, còn lại muốn bao nhiêu thì tùy

    @Override
    public void showLearningOutcomes() {
        String str = String.format("Horse |%-15s|%4d|%6.2f|%6.2f|%s",
                        name, yob, weight, study(),  colorSaddle);
        System.out.println(str);
    }
}   
*/

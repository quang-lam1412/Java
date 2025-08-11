
package data;
//Herbivore: động vật ăn cỏ
public abstract class Herbivore {
    //props
    protected String name;
    protected int yob;
    protected double weight;
    //constructor
    public Herbivore(String name, int yob, double weight) {
        this.name = name;
        this.yob = yob;
        this.weight = weight;
    }
    //getter
    public String getName() {
        return name;
    }

    public int getYob() {
        return yob;
    }

    public double getWeight() {
        return weight;
    }
    //method showInfor: override toString
    //toString: là hàm return 1 String(chuỗi tạo từ các prop của object)
    //ai gọi toString thì sẽ nhận được chuỗi(lưu, in, xử lý)
    
    //showInfor:1 hàm tạo ra String giống toString nhưng lại in ra màn hình
    
//    public void showInfor(){
//        String str = String.format("Herbivore|%-10s|%4d|%6.2f", 
//                                                name, yob, weight);
//        System.out.println(str);
//    }

    @Override
    public String toString() {
        String str = String.format("Herbivore|%-10s|%4d|%6.2f", 
                                                name, yob, weight);
        return str;
    }
    
    //mỗi một Herbivore thì sẽ có cách học khác nhau
    //vd: con ngựa thì vừa học vừa hú hí
    //      thỏ vừa học vừa nhảy
    //      khỉ thì học bằng cách bắt chước(mimic)
    //nên anh nói rằng study là 1 hàm không công thức rõ ràng
    
    public abstract double study();
    //vì nó học khác nhau, và mỗi con vật sẽ có cách in ra điểm số khác nhau
    public abstract void showLearningOutcomes();
}
/*
//props

//constructor: k phải lúc nào cx cần contructor rỗng để ng dùng nhập,
mà bài này để luyện tập k cần ng dùng nhập giá trị, nên mình tạo phễu 
đủ thông tin.

//getter: và mình đừng để getter private nhé, vì làm v k có ai lấy đc nên props private.
//setter: k có nhu cầu tạo vì ng ta có thể sửa giá trị 
//method:showInfor
public void showInfor(){
       String str = String.format("Herbivore|%-10s|%4d|%6.2f", name, yob, weight);
                    này tạo thành một cái chuỗi đẹp rồi lưu và str và bỏ vào sout in ra,
và nhược d của điểm  hàm này là nó tạo ra một cái chuỗi r in ra thôi và k phải lúc nào 
mình cũng muốn in cái chuỗi, đôi khi mình muốn lấy cái chuỗi đó để lưu trữ thông tin 
thì ta làm sao? 
ta có hàm toString(): hàm này nó sẽ biến cái chuỗi mình thành một cái obj ví dụ trng obj nó có 
name, yob, weight. thì nó biến những cái này htnhanf chuỗi. giống kiểu mình biến obj thành một cái 
chuỗi. hàm này nó chỉ đưa cho mình một cái chuỗi thôi 
ví dụ: sintax toString:
public String toString(){
 return "Herbivore{"+"name=" + name + "yob"...
khi in vầy thì rất là xấu nên đôi khi người làm vầy
public String toString(){
String str = String.format("Herbivore|%-10s|%4d|%6.2f", name, yob, weight);
 return str;

vậy giống nhau giữ hàm toString và showInfor là:
2 thằng đều tạo ra cái chuỗi. khác nhau là showInfor nó chỉ dùng cái chuỗi để in thôi mình k sài đc chỉ đc
thoi còn toString mình có thể lưu cái chuỗi đó sài hay làm j thì làm
vầy cái showInfor thì nó in đẹp hơn, còn toString nó tiện hơn vì mình dùng chuỗi chỉnh sửa j cx đc. 

//method showInfor: override toString
//toString: là hàm return 1 String(chuỗi tạo từ các prop của object)
//ai gọi toString thì sẽ nhận được chuỗi(lưu, in, xử lý)    
//showInfor:1 hàm tạo ra String giống toString nhưng lại in ra màn hình(mình không lưu đc chuỗi đó)

@Override
    public String toString() {
        String str = String.format("Herbivore|%-10s|%4d|%6.2f", 
                                                name, yob, weight);
        return str;
    } retủn ra cái chuỗi

public abstract double study();
    //vì nó học khác nhau, và mỗi con vật sẽ có cách in ra điểm số khác nhau
    public abstract void showLearningOutcomes();
*/

















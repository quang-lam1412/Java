package data;
//Herbivore không nên tham gia clb người ham học
//vì nếu làm như vậy thì con gì ăn cỏ cũng ham học, cũng mê học
//"con bò" cũng ham học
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
//23:00:00

















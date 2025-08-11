package data;
//chế ra cái khuôn chuyên đúc ra các hình tam giác
//các object là tam giác
public class Triangle {
    protected double edgeA;
    protected double edgeB;
    protected double edgeC;
   
    //private double perimeter = edgeA + edgeB + edgeC;
    //Không nên lưu trữ chu vi hay thuộc tính vì
    //1.nếu mình tạo ra nó và mình lưu trữ nó nó sẽ có getter
    //  và setter => sẽ có người chỉnh sửa giá trị của chu vi
    
    //2.diện tích hay chu vi có thể tính được từ 3 cạnh trước
    //nên k cần lưu, khi nào cần thì tính và mắt công ngta nhập sai nx
    //tạo phễu:tạo constructor cái phễu là method đặc biệt nên k cần đầu ra
    public Triangle(double edgeA, double edgeB, double edgeC) {
        this.edgeA = edgeA;
        this.edgeB = edgeB;
        this.edgeC = edgeC;
    }
    //getter

    public double getEdgeA() {
        return edgeA;
    }

    public double getEdgeB() {
        return edgeB;
    }

    public double getEdgeC() {
        return edgeC;
    }
    //get chu vi
    public double getPerimeter() {
        return edgeA + edgeB + edgeC;
    }
    //get diện tích
    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p-edgeA) * (p-edgeB) * (p-edgeC));
    }
    //method showInfor:
    public void showInfor(){
        String str = String.format("Triangle     |%5.2f|%5.2f|%5.2f|%5.2f|%5.2f",
                        edgeA, edgeB, edgeC, getPerimeter(), getArea());
        //String format là nó sẽ lưu lại cái đoạn mà mình có thể in ra đc
        // và ở đây nó in ra kiểu của printf.
        System.out.println(str);
        //sau đó bỏ vào println thì mình k cần tự xúng dòng nó sẽ làm cho mình luôn
    }
}

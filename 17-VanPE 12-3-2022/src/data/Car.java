package data;
//car là cái khuôn đúc ra cái xe 
//Comparable: hội những người thích đố kỵ (interface)
public class Car implements Comparable<Car>{
    //props
    private String carID;
    private Brands brands;
    private String color;
    private String frameID;
    private String engineID;
    //constructor
    //rỗng
    public Car() {
    }
    //full thông tin
    public Car(String carID, Brands brands, String color, String frameID, String engineID) {
        this.carID = carID;
        this.brands = brands;
        this.color = color;
        this.frameID = frameID;
        this.engineID = engineID;
    }
    //getter và setter

    public String getCarID() {
        return carID;
    }

    public Brands getBrands() {
        return brands;
    }

    public String getColor() {
        return color;
    }

    public String getFrameID() {
        return frameID;
    }

    public String getEngineID() {
        return engineID;
    }
    //

    public void setCarID(String carID) {
        this.carID = carID;
    }

    public void setBrands(Brands brands) {
        this.brands = brands;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFrameID(String frameID) {
        this.frameID = frameID;
    }

    public void setEngineID(String engineID) {
        this.engineID = engineID;
    }
    //

    @Override
    public String toString() {
        String str = String.format("%s,%s,%s,%s,%s,",
                carID, brands.getBrandID(), color, frameID, engineID);
        return str;
    }
    
    
    public String screenString() {
        String str = String.format("%s\n%s, %s, %s, %s,",
                brands, carID, color, frameID, engineID);
        return str;
    }
        
    @Override
    public int compareTo(Car that){
        //so thăng this với thằng that
        String brandNameThis = this.brands.getBrandName();//vào this vô cái brands và lấy cáigetBrandName nó ra
        String brandNameThat = that.brands.getBrandName();
        if(brandNameThis.compareTo(brandNameThat) > 0){
            return 1;
        }else if(brandNameThis.compareTo(brandNameThat) == 0){// 2 này bằng thì 
            if(this.getCarID().compareTo(that.getCarID()) > 0){//sếp theo carid
                return 1;
            }
        }
        return -1;
    }
    
}

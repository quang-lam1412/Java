
package data;

/*
đề bài nếu mà + public, - private,$procted, default là k để j hết
nghĩa là nếu default thì k cần ghi
*/
public class Brands {
    //attributes
    private String brandID, brandName,soundBrand;
    private double price;
    
     //contructor

    public Brands(String brandID, String brandName, String soundBrand, double price) {
        this.brandID = brandID;
        this.brandName = brandName;
        this.soundBrand = soundBrand;
        this.price = price;
    }
    
   

    public Brands() {
    }
    
    //getter

    public String getBrandID() {
        return brandID;
    }

    public String getBrandName() {
        return brandName;
    }

    public String getSoundBrand() {
        return soundBrand;
    }

    public double getPrice() {
        return price;
    }
    //setter

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public void setSoundBrand(String soundBrand) {
        this.soundBrand = soundBrand;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    //tótring

    @Override
    public String toString() {
       String str = String .format("%s, %s, %s: %.3f",brandID, brandName,soundBrand, price);
       return str;
    }
    
}

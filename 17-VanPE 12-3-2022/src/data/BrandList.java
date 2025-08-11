

package data;

import com.sun.org.apache.xml.internal.serializer.utils.StringToIntTable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import tool.Inputter;
import ui.Menu;

/*
    BrandList là người quản lý ds các Brand
*/
public class BrandList {
    //public class BrandList extends ArrayList<Brands>: này là tôi là 1 ArrayList
    //public class BrandList { |ArrayList<Brands> brandList = new ArrayList<>(): nà là tôi 
    //sở hữu 1 ArrayList 
    //=> 2 này giống nhau nhưng dùng cách public class BrandList
    //nếu k có tạo cái contructor nào thì class sẽ tự động có contructor rỗng.nhưng
    //khi tạo 1 contructor dầy đủ mà mún có contructor rỗng thì phải tạo
    

    ArrayList<Brands> brandList = new ArrayList<>();
  //khai báo kiểu data(mảng)|<chỉ có kiểu này ms vào mảng>| tên = new tạo 1 mảng
    //method giúp thao tác với ds brandList
    public boolean loadFromFile(String url){
        File f = new File(url);//biến chuỗi thành file
        //muốn đọc file thì dùng BufferedReader
        try{
            //đọc file
            BufferedReader reader = new BufferedReader(new FileReader(f));
            
            String line = reader.readLine();
            //reader.readLine: lấy mình 1 dòng nếu dòng !null thì nó sẽ vô while
            while(line != null){
                //xử lí dòng
                StringTokenizer st = new StringTokenizer(line, ",");//băm 1 hagf và dựa trên dấu ,
                String id = st.nextToken().trim();//st.nextToken()băm.trim:xóa khoảng cách thừa
                String name = st.nextToken().trim();
                String str = st.nextToken().trim();
                //hash stage 2
                st = new StringTokenizer(str, ":");
                String sound = st.nextToken().trim();
                double price = Double.parseDouble(st.nextToken().trim());
                //parseDouble: bấm 1 chuỗi thành một sô double
                //dùng dữ kiện đúc Brand mới
                Brands nBrand = new Brands(id, name, sound, price);//tạo 1 obj ms từ Brands và lấy dữ liệu
                brandList.add(nBrand);//thêm bỏ vào ds
                line = reader.readLine();
                //reader.readLine: lấy mình 1 dòng nếu dòng !null thì nó sẽ vòng lại 
                //và đọc tiếp chưa thoát while
            }
            return true;
        }catch(Exception e){//e là cái lỗi của mình bắt đc 
            System.out.println("File Brand error " + e);//in e là in ra cái lỗi lun,Exception là bắt lỗi
            return false;
        }
    }
    //hàm in
    public void listBrands(){
        if(brandList.isEmpty()){
            System.out.println("Brand List nothing to print");
            return;//ngừng luôn
        }
        System.out.println("______BrandList______");
        for (Brands item : brandList) {
            System.out.println(item);//sout thì nó tự gọi tOString nếu như đối tượng có toString
            //nên k cần viết
        }
    }
    //hàm tìm kiếm vị trí
    public int searchID (String ID){
        for(int i = 0; i <= brandList.size() - 1; i++){
            if(brandList.get(i).getBrandID().equals(ID)){
                return i;
            }
        }
        return -1;
    }
    //thêm brand mới
    public void addBrand(){
        //id
        boolean isDup = false;
        String id;
        do{
            isDup = false;//reset
            id = Inputter.getString("Input brand id: ", 
                        "That field not required");
            //Inputter: hàm này để public ở bài nào á, nên thì gọi vào sài
            //check dup
            for (Brands brand : brandList) {
                if(brand.getBrandID().equals(id)){
                    isDup = true;  
                    System.out.println("ID is duplicate");
                }
            }
        }while(isDup);
        //name,sound,price
        String name = Inputter.getString("Input BrandName: ", 
                    "That field is required!!!");
        String sound = Inputter.getString("Input Sound Brand: ", 
                    "That field is required!!!");
        double price;
        do{
            price = Inputter.getADouble("Input price: ", 
                    "That field is required!!!");
            if(price < 0){
                System.out.println("Price must to Positive real number");
            }
        }while(price < 0);
        //dùng nguyên liệu đã thu thập để đúc ra brand
        Brands nBrand = new Brands(id, name, sound, price);
        brandList.add(nBrand);
        System.out.println("Brand Adding is successful");
    }
    public void updateBrand(){
        String keyId = Inputter.getString("Input Brand id you wanna update",
                "That field not required!!!");
        int pos = this.searchID(keyId);
        if(pos == -1){
            System.out.println("Not found");
        }else{
            System.out.println("Brand information before updating");
            System.out.println(brandList.get(pos));
            //---------
            System.out.println("Updating...");
            String name = Inputter.getString("Input new BrandName: ", 
                        "That field is required!!!");
            String sound = Inputter.getString("Input new Sound Brand: ", 
                        "That field is required!!!");
            double price;
            do{
                price = Inputter.getADouble("Input new price: ", 
                        "That field is required!!!");
                if(price < 0){
                    System.out.println("Price must to Positive real number");
                }
            }while(price < 0);
            //update
            brandList.get(pos).setBrandName(name);
          //mảng| vị trí| set lai(cái name ms)
            brandList.get(pos).setSoundBrand(sound);
            brandList.get(pos).setPrice(price);
            //
            System.out.println("Brand updating successful");
        }
        
    }
    
    
    public void searchBrand(){
        String keyId = Inputter.getString("Input Brand id you wanna update",
                "That field not required!!!");
        int pos = this.searchID(keyId);
        if(pos == -1){
            System.out.println("Not found");
        }else{
            System.out.println("Brand information before updating");
            System.out.println(brandList.get(pos));
            //---------
        }
    }
    
    public Brands getUserChoice(){
        Menu menuBrand = new Menu("<-BrandListMenu--<3");//tạo menu 
        return menuBrand.ref_getChoice(brandList);//gọi brandList và lấy lựa chọn tra ra lựa chọn
    }
    
    public boolean saveToFile(String url){
        File f = new File(url);
        try{
           //xử lý file
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(f));
            for (Brands brands : brandList){
                writer.write(brands.toString());
                writer.write("\n");
            }
           writer.flush();
           return true;
        }catch(Exception e){
            System.out.println("Save Car list Error "+ e);
        }
        return false;
    }
}
/*
java mvc(PRJ)
java swing
java Sqring
java Sl

fronent(html, css,bootsrap, js
*/
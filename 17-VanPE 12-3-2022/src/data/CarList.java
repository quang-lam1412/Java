package data;
//carList người quản lí danh sách các chiếc xe 

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;
import tool.Inputter;

public class CarList {
    //danh sách các chiếc xe cần quản lí
    //CarList quản lý danh sách(mảng) những chiếc xe carList và ảnh có 1 nhan viên
    //quản lý brandList(ng quản lý)(hãng độ xe)
    ArrayList<Car> carList = new ArrayList<>();
    BrandList brandList;
    //constructor
    public CarList(BrandList bList){
        this.brandList = bList;
    }
    //đọc file
    public boolean loadFromFile(String url){
        File f = new File(url);
        try{
            //xử lý đọc file
            BufferedReader reader = new BufferedReader(new FileReader(f));
            String line = reader.readLine();
            while(line != null){
                //xử lý dòng
                StringTokenizer st = new StringTokenizer(line, ",");
                String cid = st.nextToken().trim();
                String branđI = st.nextToken().trim();
                String color = st.nextToken().trim();
                String fid = st.nextToken().trim();
                String eid = st.nextToken().trim();
                //từ brandId tìm brand
                int pos = brandList.searchID(branđI);
                //đưa vị trí của branđI
                Brands brand = brandList.brandList.get(pos);
                //tạo biến lưu lại =           brandList:mảng lý có ds là brandList.get để lấy giá trị vị trí pos 
                //tạo
                Car nCar = new Car(cid, brand, color, fid, eid);
                carList.add(nCar);//lưu
                
                
                line = reader.readLine();
            }
            return true;
        }catch(Exception e){
            System.out.println("Car File error" + e);
            return false;
        }
    }
    
    ///hàm in 
    public void listCars(){
        if(carList.isEmpty()){
            System.out.println("Car List nothing to print");
            return;//ngửng luôn
        }
        Collections.sort(carList);
        //còn danh sách nếu còn thì
        System.out.println("__CarList__");
        for (Car Car : carList) {
            System.out.println(Car.screenString());
        }
    }
    
    //tìm vị trí theo carID
    public int searchID (String carID){
        for(int i = 0; i <= carList.size() - 1; i++){
            //chạy từ đầu đến cưới ds
            if(carList.get(i).getCarID().equals(carID)){
                //hỏi có thằng naaof trong ds(carList.get(i))
                //mà cái mã của nó(getCarID()) bằng vs carID mà t tìm k
                return i;//có thì dưa vị trí
            }
        }
        return -1;
    }
    
    public int searchFrame (String fID){
        for(int i = 0; i <= carList.size() - 1; i++){
            if(carList.get(i).getFrameID().equals(fID)){
                return i;
            }
        }
        return -1;
    }
    //tìm xe theo engine
    public int searchEngine (String eID){
        for(int i = 0; i <= carList.size() - 1; i++){
            if(carList.get(i).getEngineID().equals(eID)){
                return i;
            }
        }
        return -1;
    }
    //thêm 1 chiếc xe 
    //1:42:24
    public void addCar(){
        //thu thập
        //cid
        boolean isDup = false;//reset
        String cid;
        do{
            isDup = false; //reset
            //mời nhập
            cid = Inputter.getString("Input CarID: ", 
                    "That field is required");
            //kiểm trùng
            if(this.searchID(cid) !=  -1){//nếu mình tìm đc cái id thì nó có r
                //là bị trùng
                isDup = true;
                System.out.println("Car id is duplicate");
            }
        
        }while(isDup);
        //brand
        Brands brand = brandList.getUserChoice();
        //color
        String color = Inputter.getString("Input color", "That is required");
        //fid
        String fid;
        do{
            isDup = false; //reset
            //mời nhập
            fid = Inputter.getString("Input frameID: ", 
                    "Frame must be match F00000", "F\\d{5}");
            //kiểm trùng
            if(this.searchFrame(fid) !=  -1){
                isDup = true;
                System.out.println("Car id is duplicate");
            }
        }while(isDup);
        //eid
        String eid;
        do{
            isDup = false; //reset
            //mời nhập
            eid = Inputter.getString("Input EngineID: ", 
                    "Frame must be match E00000", "E\\d{5}");
            //kiểm trùng
            if(this.searchFrame(eid) !=  -1){
                isDup = true;
                System.out.println("Car id is duplicate");
            }
        }while(isDup);
        //tạo
        Car nCar = new Car(cid, brand, color, fid, eid);
        carList.add(nCar);
        System.out.println("Car adding is sucefull");
    }
    public void printBasedBrandName (){
        String key = Inputter.getString("Input a part of brandName you wanna print", 
                "That field is required");
        int count = 0;
        for (Car car : carList) {
            if(car.getBrands().getBrandName().contains(key)){
                System.out.println(car.screenString());
                count++;
            }
        }
        
        if(count == 0){
            System.out.println("No car is detected!");
        }
    }
    
    public boolean removeCar(){
        String keyId = Inputter.getString("Input CarId you wanna find: ",
                "That field is required");
        int pos = this.searchID(keyId);
        if(pos == -1){
            System.out.println("Not find");
            return false;
        }else{
            System.out.println("Car before Removing");
            System.out.println(carList.get(pos).screenString());
            carList.remove(pos);
            System.out.println("Removing is successful");
            return true;
        }
    }
    
    public void searchCar(){
        String keyId = Inputter.getString("Input CarId you wanna find: ",
                "That field is required");
        int pos = this.searchID(keyId);
        if(pos == -1){
            System.out.println("Not find");
            
        }else{
            System.out.println("Car before Removing");
            System.out.println(carList.get(pos).screenString());
         
            
        }
    }
    
    public boolean updateCar(){
        String keyId = Inputter.getString("Input CarId you wanna update: ",
                "That field is required");
        int pos = this.searchID(keyId);
        if(pos == -1){
            System.out.println("Not find");
            return false;
        }else{
            System.out.println("Car before updating");
            System.out.println(carList.get(pos).screenString());
            //thu thập
            Brands brand = brandList.getUserChoice();
        //color
        String color = Inputter.getString("Input color", "That is required");
        boolean isDup = false;
        //fid
        String fid;
        do{
            isDup = false; //reset
            //mời nhập
            fid = Inputter.getString("Input frameID: ", 
                    "Frame must be match F00000", "F\\d{5}");
            //kiểm trùng
            if(this.searchFrame(fid) !=  -1){
                isDup = true;
                System.out.println("Car id is duplicate");
            }
        }while(isDup);
        //eid
        String eid;
        do{
            isDup = false; //reset
            //mời nhập
            eid = Inputter.getString("Input EngineID: ", 
                    "Frame must be match E00000", "E\\d{5}");
            //kiểm trùng
            if(this.searchFrame(eid) !=  -1){
                isDup = true;
                System.out.println("Car id is duplicate");
            }
        }while(isDup);
        
        //cập nhật vào 
        carList.get(pos).setBrands(brand);
        carList.get(pos).setColor(color);
        carList.get(pos).setFrameID(fid);
        carList.get(pos).setEngineID(eid);
            System.out.println("Removing is successful");
            return true;
        }
    }
    
    public boolean saveToFile(String url){
        File f = new File(url);
        try{
           //xử lý file
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(f));
            
            for (Car car : carList) {
                writer.write(car.toString());
                writer.write("\n");
            }
           writer.flush();//save lại trc khi thoát
           return true;
        }catch(Exception e){
            System.out.println("Save Car list Error "+ e);
        }
        return false;
    }

}

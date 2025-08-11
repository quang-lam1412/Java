package data;
//PetManagement: là một cái khuôn tạo ra anh quản lí danh sách 
// các con Pet anh quản lí này sẽ có các method giúp thao tác với ds mà ảnh quản lý

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.StringTokenizer;
import tool.Inputter;

/*
    1. Thêm mới 1 con cún
    2. Thêm mới 1 con mèo
    3. in ra danh sách thú cưng
    4. tìm kiếm thú cưng theo tên
    5. update thú cưng theo id
    6. remove thú cưng theo id
    7. sắp xếp thú cưng theo trọng lượng
    8. save file and quit
*/
public class PetManagement {
    //props
    ArrayList<Pet> petList = new ArrayList<>();
    
    //method giúp xử lý Petlist
    public void initData(){
        petList.add(new Dog("D001", "Tuấn", "Red", 6.3, "I <3 U"));
        petList.add(new Dog("D002", "Toàn", "Yélầu", 2.1, "Yellow"));
        petList.add(new Dog("C001", "Tùng", "Nâu", 4.2, "Mỹ Diệu"));
        petList.add(new Dog("C002", "Thông", "Tím", 5.2, "Thông tìm"));
    }
    //method: in danh sách 
    //phải nạp vào danh sách, thì ms in đc
    public void showPetList(){
        if(petList.isEmpty()){
            System.out.println("Nothing to print");
            return;//ngừng luôn không đọc xuống nữa
        }
        for (Pet item : petList) {
            item.showInfor();
        }
    }
    
    //method: sắp sếp danh sách theo cân nặng
    public void sortPetListByWeight(){
        //tạo trong tài
        Comparator orderByWeight= new Comparator<Pet>() {
            @Override
            public int compare(Pet t1, Pet t2) {
               if(t1.getWeight() > t2.getWeight()){
                   return 1;
               }
               return -1;
            }
        };
        //nạp anh trọng tài vào ds
        Collections.sort(petList, orderByWeight);
    }
    
    //nhận id tìm vị trí
    //k chạy fore đc vì k có vị trí
    public int searchPetIndexById(String keyId){
        for(int i = 0;i <= petList.size() - 1; i++){
            if(petList.get(i).getId().equals(keyId)){
            
                return i;//return i là vị trí
            }
        }
        return -1;
    }// hàm này nó sẽ tìm dựa trên keyId và đưa cho mình cái vị trí của 
    //pet   :L H H T T 
    //vị trí:0 1 2 3 4 (nó đưa cái này) 
    //con pet.
    
    //nhận id tìm object--------------------------
    public Pet searchPetById(String keyId){
        int pos = this.searchPetIndexById(keyId);
        return pos == -1 ? null : petList.get(pos);
    }//hàm này nó cx dựa trên keyId nhưng petList(danh sách).get(giá trị)(pos)(vị tri): nó 
    //sẽ đưa mình cn pet lun. nghĩa là nó sẽ đưa cn pet tại vị trí nào đó ví dụ
    //pet   :L H H T T (nó đưa cái này) hiểu đơn giản là giá trị 
    //vị trí:0 1 2 3 4 
    
    
    //xin id in object
    //này nó k nhận đầu vào
    //hàm này là overload của hàm trên. trên nhận keyid này nó
    //k nhaajb mà ik xin
    public void searchPetById(){
        String keyId = Inputter.getString("Input id you wanna find:","That filed is required!!!");
        Pet pet = this.searchPetById(keyId);//đầu ra là pet tạo kiểu data pet
        if(pet == null){
            System.out.println("This pet not exist");
        }else{
            System.out.println("Pet information");
            pet.showInfor();
        }
    }
    //6. remove thú cưng theo id
    public void removePetById(){
        String keyId = Inputter.getString("Input id you wanna update:","That fileld is required!!!");
        Pet pet = this.searchPetById(keyId);
        if(pet == null){
            System.out.println("This pet not exist");
        }else{
            System.out.println("Pet information");
            pet.showInfor();
            petList.remove(pet);
            System.out.println("Removing is successful");
        }
    }
    //5. update thú cưng theo id
    public void updatePetById(){
        String keyId = Inputter.getString("Input id you wanna update:","That fileld is required!!!");
        Pet pet = this.searchPetById(keyId);
        if(pet == null){
            System.out.println("This pet not exist");
        }else{
            System.out.println("Pet information");
            pet.showInfor();
            System.out.println("updating");
            //thu thập thông tin
            String newOwner = Inputter.getString("Input owner: ","that field is required");
            String newColor = Inputter.getString("Input color: ","that field is required");
            double newWeight = Inputter.getADouble("Input weight: ","that field is required");
            //gán
            pet.setColor(newColor);
            pet.setOwner(newOwner);
            pet.setWeight(newWeight);
            //xử lý vòng cổ hay ribbon
            if(pet instanceof Dog){ //con pet này có đc đúc ra từ khuôn cn chó hay k
                //pet 
                String newNecklace = Inputter.getString("Input necklace: ",
                        "That field is required!!");
                ((Dog) pet).setNecklace(newNecklace);
            }else{
                String newRibbon = Inputter.getString("Input ribbon: ",
                        "That field is required!!");
                ((Cat)pet).setRibbon(newRibbon);
            }
            //thông báo 
            System.out.println("Updating is successfull");
        }//0:47:54
    }
    //thêm 1 con chó
    public void addNewDog(){
        boolean isDup = false;
        //thu thập thông tin cho thú cưng mới
        String id;
        do{
            isDup = false;//reset
            id = Inputter.getString("Input your Dog is id: ", 
                   "Your id isn't matched Dxxx",
                   "[dD]\\d{3}").toUpperCase();//[dD]\\d{3}: là nhập chữ thường 
            //hay hoa j cx đc nhưng .toUpperCase(): là ta chỉ lấy chữ hoa.
            //tìm xem id có ai trùng chưa 
            for (Pet item : petList) {
                if(item.getId().equals(id)){
                    isDup = true;
                    System.out.println("Id is duplicate");
                }//1:34:55
            }
        }while(isDup);
        String Owner = Inputter.getString("Input owner: ","that field is required");
        String Color = Inputter.getString("Input color: ","that field is required");
        double Weight = Inputter.getADouble("Input weight: ","that field is required");
        String necklace =  Inputter.getString("Input necklace: ","that field is required");
        
        //tạo
        Dog nDog = new Dog(id, Owner, Color, Weight, necklace);
        petList.add(nDog);
        System.out.println("Adding is successful");
    }
    //thêm 1 con mèo
    public void addNewCat(){
        boolean isDup = false;
        //thu thập thông tin cho thú cưng mới
        String id;
        do{
            isDup = false;//reset
            id = Inputter.getString("Input your Cat is id: ", 
                   "Your id isn't matched Cxxx",
                   "[cC]\\d{3}").toUpperCase();
            //tìm xem id có ai trùng chưa 
            for (Pet item : petList) {
                if(item.getId().equals(id)){
                    isDup = true;
                    System.out.println("Id is duplicate");
                }
            }
        }while(isDup);
        String Owner = Inputter.getString("Input owner: ","that field is required");
        String Color = Inputter.getString("Input color: ","that field is required");
        double Weight = Inputter.getADouble("Input weight: ","that field is required");
        String ribbon =  Inputter.getString("Input ribbon: ","that field is required");
        
        //tạo
        Cat nCat = new Cat(id, Owner, Color, Weight, ribbon);
        petList.add(nCat);
        System.out.println("Adding is successful");
    }
    //method đọc file
    //method nhận vào url
    public boolean loadFromFile(String url){
        petList.clear();//xóa hết trc khi đọc
        //từ url tạo ra obj File
        File f = new File(url);//f là file của anh
        //muốn đọc data trong f, bufferReader
        try{
            BufferedReader reader = new BufferedReader(new FileReader(f));
            String line = reader.readLine();//nó sẽ đưa 1 hàng dc file
            
            
            
            while(line != null){
                //xử lý dòng thành object
                StringTokenizer st = new StringTokenizer(line, "|");
                String id = st.nextToken().trim();//băm từng khúc. trim xóa cách thừa
                String owner = st.nextToken().trim();
                String color = st.nextToken().trim();
                double weight = Double.parseDouble(st.nextToken().trim());
                String special = st.nextToken().trim();
                Pet pet = null;
                if(id.matches("[Dd]\\d{3}")){
                    pet = new Dog(id, owner, color, weight, special);
                }else{
                    pet = new Cat(id, owner, color, weight, special);
                }
                petList.add(pet);
                line = reader.readLine();
            }
            return true;
        }catch(Exception e){
            System.out.println(e);
            System.out.println("File lỗi");
            return false;
        }
    }
    //method  saveTofile(): lưu lại những j đã làm vào file
    public boolean saveToFile(String fileName){
        //từ url làm thành file , cái link bên program biến thành cái file
        File f = new File(fileName);//f là file của mình
        //outputStreamWriter : giúp mình viết lên file
        try{
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(f));//nhớ này để đc file,
            //và file của mình trắng xóa lun k có j nên dùng writer để ghi lên 
            //chạy fore r ghi lên.
            for (Pet item : petList) {
                writer.write(item.toString());//viết lên cái file(in) trng file
                writer.write("\n");
            }
            writer.flush();//lưu xng mới đóng file
            return true;
        }catch(Exception e){//e chính là lỗi mình bắt đc
            System.out.println("File lỗi");
            return false;
        }
    }
    
}

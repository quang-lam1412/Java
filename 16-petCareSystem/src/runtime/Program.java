package runtime;
//2:02:37 mản lý việc nhập
//1:23:42
import data.PetManagement;
import java.util.Scanner;
import tool.Inputter;
import ui.Menu;

public class Program {
  
    public static void main(String[] args) {
        //String url = "D:\\K18F3MasterJavaoop\\16-petCareSystem";
        String url = "D:\\K18F3MasterJavaoop\\16-petCareSystem\\petList.txt";
        
        

        
        PetManagement pm = new PetManagement();
        
        //pm.initData();
        pm.loadFromFile(url);
        //làm menu
        Menu menu  = new Menu("Pet care system Menu <3");
        menu.addNewOption("Add new dog");
        menu.addNewOption("Add new cat");
        menu.addNewOption("print pet list");
        menu.addNewOption("search pet by id");
        menu.addNewOption("update pet by id");
        menu.addNewOption("remove pet by id");
        menu.addNewOption("sort pet order by weight");
        menu.addNewOption("save file and quite");
        //System.out.println(pm.searchPetById("C001"));
        int choice;
        while(true){
            menu.print();
            choice = menu.getChoice();
            switch(choice){
                case 1:{
                   pm.addNewDog();
                   break;
                }
                case 2:{
                    pm.addNewCat();
                    break;
                }
                case 3:{
                    pm.showPetList();
                    break;
                }
                case 4:{
                    pm.searchPetById();
                    //System.out.println(pm.searchPetById("C001"));
                    break;
                }
                case 5:{
                    pm.updatePetById();
                    break;
                }
                case 6:{
                    pm.removePetById();
                    break;
                }
                case 7:{
                    pm.sortPetListByWeight();
                    break;
                }
                case 8:{
                    pm.saveToFile(url);
                    System.out.println("See you again");
                    return;// thoát luôn
                }
                
            }
        }
        //pm.showPetList();
        //pm.sortPetListByWeight();
        //pm.updatePetById();
        //pm.showPetList();
        
        //System.out.println(pm.searchPetIndexById("C001"));
        //System.out.println(pm.searchPetById("C003"));//null
        
        //pm.searchPetById();
        //test nhâp Dxxx voi x la digit
        //String check = Inputter.getString("nhap di", "ngu","D\\d{3}");
        //System.out.println("check = "+check);
    }
    
}
/*
    Viết 1 chương trình quản lý thú cưng (DOG | CAT)
    1. Thêm mới 1 con cún
    2. Thêm mới 1 con mèo
    3. in ra danh sách thú cưng "done"
    4. tìm kiếm thú cưng theo tên
        nhận id tìm vị trí
        nhận id tìm object
        xin id in object

    5. update thú cưng theo id
    6. remove thú cưng theo id
    7. sắp xếp thú cưng theo trọng lượng "done"
    8. save file and quit

    khi thêm mới id của pet k được trùng với id ở trong danh sách
    id của pet phải thỏa theo format "D001| C001"
    một con Pet có nhửng thuộc tính owner , color, weight, BMI
    
    Dog: necklace
    Cat: ribbon

    yêu cầu chung: nhập chuẩn | nhập bậy bạ là chữi
*/
/*
1:45:16 nói về toString là trng class dog hay pet nó có 1 hàm là 
toString hàm này nó sẽ tự động chạy khi trng sout. nên nó k in
địa chỉ mà in ra ,cái obj lun
*/
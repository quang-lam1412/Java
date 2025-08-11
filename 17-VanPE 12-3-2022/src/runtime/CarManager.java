package runtime;
//đây là program
//1 tiếng
//1:08

import data.BrandList;
import data.CarList;
import ui.Menu;


public class CarManager {

    
        public static void main(String[] args) {
        String urlBrand = "D:\\K18F3MasterJavaoop\\17-VanPE 12-3-2022\\brands.txt";
        String urlCar = "D:\\K18F3MasterJavaoop\\17-VanPE 12-3-2022\\cars.txt";
        BrandList b1 = new BrandList();
        b1.loadFromFile(urlBrand);
        //b1.listBrands();
        //b1.addBrand();//thêm
        //b1.updateBrand();//update
        //b1.listBrands();//in
        //tạo anh quản lí danh sách các chiến xe
        CarList cl = new CarList(b1);//bl là thằng quản lý các nhãn hiệu
        //mà muốn có thằng qurn lý nhng chiếc xe thì ta phải có thằng quản lý các nhãn hiệu tên bl.
        cl.loadFromFile(urlCar);//lấy dữ liệu từ file car dii
        /*cl.listCars();//in  ra xem
        cl.addCar();//thêm 1 car
        cl.listCars();//in ra xem thay đổi*/

        //tạo menu
        Menu menu = new Menu("_____Menu_____");
        menu.addNewOption("List all brands");
        menu.addNewOption("Add a new brand");
        menu.addNewOption("Search a brand based on its ID");
        menu.addNewOption("Update a brand");
        menu.addNewOption("Save brands to the file, named brands.txt");
        menu.addNewOption("List all cars in ascending order of brand names");
        menu.addNewOption("List cars based on a part of an input brand name");
        menu.addNewOption("Add a car");
        menu.addNewOption("Remove a car based on its ID");
        menu.addNewOption("Update a car based on its ID");
        menu.addNewOption("Save cars to file, named cars.txt");
        int choice;
        while(true){
            menu.print();
            choice = menu.getChoice();
            switch(choice){
                case 1:{
                    b1.listBrands();
                    break;
                }
                case 2:{
                    b1.addBrand();
                    break;
                }
                case 3:{
                    b1.searchBrand();
                    break;
                }
                case 4:{
                    b1.updateBrand();
                    break;
                }
                case 5:{
                    b1.saveToFile(urlBrand);
                    break;
                }
                case 6:{
                    cl.listCars();
                    break;
                }
                case 7:{
                    cl.printBasedBrandName();
                    break;
                }
                case 8:{
                    cl.addCar();
                    break;
                }
                case 9:{
                    cl.removeCar();
                    break;
                }
                case 10:{
                    cl.updateCar();
                    break;
                }case 11:{
                    cl.saveToFile(urlCar);
                    break;
                }
                
            }
        }
    }
    
}

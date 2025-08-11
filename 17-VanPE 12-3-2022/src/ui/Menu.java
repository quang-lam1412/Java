/*
menu :là một cái khuông chuyên đúc ra anh quản lý, chuyên quản lí các option
các lựa chọn , này có 1 cái mảng chứa các option
method dể addNewOption
method để shơ ra menu ( show ra các iption
method lấy lựa chọn của em ( của ng dùng
*/
package ui;

import data.Brands;
import java.util.ArrayList;
import tool.Inputter;


public class Menu {
    //mảng lưu các chuỗi lựa chọn
    public ArrayList<String> optionList = new ArrayList<>();
    public String title;
    
    //contructỏr

    public Menu(String title) {
        this.title = title;
    }

    public Menu() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    //addNewOption
    public void addNewOption(String newOption){
        optionList.add(newOption);
    }
    //print: in danh sách menu(các option)
    public void print(){
        int count = 1;
        System.out.println("-------"+title+"-------");
        for (String item : optionList) {
            System.out.println(count + ". " + item);
            count++;
        }
    }
    
    //method getChoice
    public int getChoice(){
        int choice = Inputter.getAnInteger("Input your choice: ",
                "Your choice must between 1 and" + optionList.size(),
                1, optionList.size());
        return choice;
    }
    
    //hàm hiển thị dah sách các brand có đánh số cho người dùng chọn lựa 
    //chọn xong thì cho ng brand mà họ đã chọn
    public Brands ref_getChoice(ArrayList<Brands> brandList){
        int count = 1;
        for (Brands brand : brandList) {
            System.out.println(count + " " + brand);
            count++;
        }
            //xin lựa chọn
            int choice = Inputter.getAnInteger("Input SEQ of Brand: ",
                    "SEQ must be between 1 and" + brandList.size(), 
                    1, brandList.size());
            //----------
            //trả ra thằng Brand mà họ đã chọn
            return brandList.get(choice - 1);//đưa họ choice - 1 vì mảng bắt đầu từ vị trí 
            //số 0
    }
    
    
}

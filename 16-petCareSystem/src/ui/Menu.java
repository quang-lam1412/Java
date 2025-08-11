/*
menu :là một cái khuông chuyên đúc ra anh quản lý, chuyên quản lí các option
các lựa chọn , này có 1 cái mảng chứa các option
method dể addNewOption
method để shơ ra menu ( show ra các iption
method lấy lựa chọn của em ( của ng dùng
*/
package ui;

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
        int choice = Inputter.getAnInteger("Input yoủ choice: ",
                "Your choice must between 1 and" + optionList.size(),//lấy kích thước danh sách các lựa chọn
                1, optionList.size());
        return choice;
    }
}

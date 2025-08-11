package com.practicalexam.student;

import com.practicalexam.student.data.Student;
import tool.Inputter;

/**
 *
 * @author FPT University - HCMC
 * Java OOP Practical Exam Template
 */




public class Cabinet {

    //StartList - do not remove this comment!!!
	int count = 0;
	Student ds[] = new Student[10];
    

    // Declare ArrayList or Array here
    
    //EndList - do not remove this comment!!!
    
    public void add() {
        //thu thập
        String id;
        boolean isDup = false;
        do{
             id = Inputter.getString("Nhập id của sing viên", 
                "Không bỏ trống");
             isDup = checkDuplicatedId(id);
             if(isDup) System.out.println("Id bị trùng rồi");
        }while(isDup);
        String name = Inputter.getString("Nhập tên sinh viên", 
                "Không bỏ trống");
        int point = Inputter.getAnInteger("Nhập điểm", 
                "Phải từ 0 - 10", 1, 10);
        //tạo 
        Student nStudent = new Student(id, name, point);

        // Print the object details after adding
    	//lưu
    	ds[count] = nStudent;
    	count++;
    	System.out.println("Danh sach sinh vien");
    	for(int i = 0; i <= count - 1; i++) {
            ds[i].Show();
    	}
    }

    public boolean checkDuplicatedId(String id) {
        // Your code here
        for(int i = 0; i <= count - 1; i++) {
            if(ds[i].getId().equals(id)){
                return true;
            }
    	}
        return false;
    }

    public void update() {
        // Print the object details after updating name/model and price
        String keyId = Inputter.getString("Nhập mã sinh viên cần cập nhật: ", 
                "That field is required");
        //từ mã tìm vị trí
        int pos = -1;
        for(int i = 0; i <= count - 1; i++) {
            if(ds[i].getId().equals(keyId)){
                pos = i;
            }
    	}
        if(pos == -1){
            System.out.println("không có sinh viên đó");
        }else{
            System.out.println("thông tin sinh viên tìm được");
            ds[pos].Show();
            //thu thập
            String name = Inputter.getString("Nhập tên mới: ", 
                    "Không bỏ trống");
            int point = Inputter.getAnInteger("Nhập điểm mới: ", 
                    "Không bỏ trống");
            //set
            ds[pos].setName(name);
            ds[pos].setPoint(point);
            System.out.println("Cập nhật sinh viên thành công");
        }
        
        System.out.println("Danh sach sinh vien");
    	for(int i = 0; i <= count - 1; i++) {
            ds[i].Show();
    	}
    }

    public void search() {
        // Print the object details after searching
        String keyId = Inputter.getString("Nhập mã sinh viên cần tìm: ", 
                "That field is required");
        //từ mã tìm vị trí
        int pos = -1;
        for(int i = 0; i <= count - 1; i++) {
            if(ds[i].getId().equals(keyId)){
                pos = i;
            }
    	}
        if(pos == -1){
            System.out.println("không có sinh viên đó");
        }else{
            System.out.println("thông tin sinh viên tìm được");
            ds[pos].Show();
        }
    }
    
    public void remove() {
        // Print the list after removing
        String keyId = Inputter.getString("Nhập mã sinh viên cần xóa: ", 
                "That field is required");
        //từ mã tìm vị trí
        int pos = -1;
        for(int i = 0; i <= count - 1; i++) {
            if(ds[i].getId().equals(keyId)){
                pos = i;
            }
    	}
        if(pos == -1){
            System.out.println("không có sinh viên đó");
        }else{
            System.out.println("thông tin sinh viên đã xóa");
            ds[pos].Show();
            //xóa bằng kĩ thuật đôn
            for(int i = pos; i <= count - 1; i++){
                ds[i] = ds[i + 1];
            }
            count--;
            //thông báo
            System.out.println("Đã xóa thành công");
        }
        
        System.out.println("Danh sach sinh vien");
    	for(int i = 0; i <= count - 1; i++) {
            ds[i].Show();
    	}
    }

    public void sort() {
        // Print the object details after sorting
    	for(int i = 0; i <= count -1; i++){
            for(int j = i+1; j <= count -1; j++){
                if(ds[i].getPoint() > ds[j].getPoint()){
                    Student tmp = ds[i];
                    ds[i] = ds[j];
                    ds[j] = tmp;
                }
            }
        }
        
        System.out.println("Danh sach sinh vien");
    	for(int i = 0; i <= count - 1; i++) {
            ds[i].Show();
    	}
    }
    
}
package com.practicalexam.student;

import com.practicalexam.student.data.Student;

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
        // Print the object details after adding
    	
    	ds[count] = new Student("SE111","Bach",8);
    	count++;
    	System.out.println("Danh sach sinh vien");
    	for(Student o: ds) {
    		o.Show();
    	}
    }

    public boolean checkDuplicatedId(String id) {
        // Your code here
        
        return true;
    }

    public void update() {
        // Print the object details after updating name/model and price

    }

    public void search() {
        // Print the object details after searching

    }
    
    public void remove() {
        // Print the list after removing

    }

    public void sort() {
        // Print the object details after sorting
    	
    }
    
}

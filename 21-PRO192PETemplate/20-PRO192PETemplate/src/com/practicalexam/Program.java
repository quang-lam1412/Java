package com.practicalexam;

import java.util.Scanner;

import com.practicalexam.student.TemplateQuestion;

/**
 *
 * @author FPT University - HCMC
 * Java OOP Practical Exam Template
 */

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Menu here (if needed)
    	TemplateQuestion hello = new TemplateQuestion();
        // Your code here
    	int choice = 0;
        do {
            
            // Menu here (if needed)
            // Your code here
    		System.out.println("Nhap vao : ");
    		choice = scanner.nextInt();
          
            switch (choice) {
                case 1: {
                	hello.insert();
                    break;
                }
                case 2: {
                    
                    break;
                }
                case 3: {
                    
                    break;
                }
                case 4: {
                    
                    break;
                }
                case 5: {

                    break;
                }
                
                // Other case here!!!
            }
        } while (choice < 1 || choice > 5);  // Modify the condition to exit the loop!!!
    }
    
}

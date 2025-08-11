
package tool;

import java.util.Scanner;

/*
Inputter: là một cái khuôn 
nhưng anh k dùng cái khuôn này để đúc
nhưng hành đọng nhập(nhập số nguyên, số thực, chuỗi ,...)
chưa có ai đứng ra chịu trách nhiệm, nên anh dùng
Inputter này làm người đúng ra chịu trách nhiệm đó
nên là các thứ trong Inputter anh dùng static 
*/
public class Inputter {
    public static Scanner sc = new Scanner(System.in);
    
    //method này chứa cá method hỗ trợ việc nhập chuẩn
    //method: ép nhập số nguyên
    public static int getAnInteger(String inpMsg, String errMsg){
        System.out.println(inpMsg);
        while(true){
            try{
            int number = Integer.parseInt(sc.nextLine());
            return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
        //method: ép nhập số nguyên trong khoảng
    public static int getAnInteger(String inpMsg, String errMsg, 
            int lowerBound, int upperBound){
        if(lowerBound > upperBound){
            int tmp = lowerBound;
            lowerBound = upperBound;
            upperBound = tmp;
        }
        System.out.println(inpMsg);
        while(true){
            try{
            int number = Integer.parseInt(sc.nextLine());
            if(number < lowerBound || number > upperBound){
                throw new Exception();
            }
            return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    // viết tiếp hàm ép nhập sô thực
    public static double getADouble(String inpMsg, String errMsg){
        System.out.println(inpMsg);
        while(true){
            try{
                double number = Double.parseDouble(sc.nextLine());
                return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    //hàm ép nhập số thực trong khoảng 
        public static Double getADouble(String inpMsg, String errMsg, 
            Double lowerBound, Double upperBound){
        if(lowerBound > upperBound){
            Double tmp = lowerBound;
            lowerBound = upperBound;
            upperBound = tmp;
        }
        System.out.println(inpMsg);
        while(true){
            try{
            Double number = Double.parseDouble(sc.nextLine());
            if(number < lowerBound || number > upperBound){
                throw new Exception();
            }
            return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    //ép nhập chuỗi , cấm rỗng
    public static String getString(String inpMsg, String errMsg){
        System.out.println(inpMsg);
        while(true){
           try{
                String str = sc.nextLine();
                if(str.isEmpty()){
                    throw new Exception();
                }
                return str;
           }catch(Exception e){
               boolean errMrg;
               System.out.println(errMsg);
            }
        }
    }
    //viết hàm nhập cấm rỗng mà phải theo yêu cầu
    public static String getString(String inpMsg, String errMsg,String regex){
        System.out.println(inpMsg);
        while(true){
           try{
                String str = sc.nextLine();
                if(str.isEmpty() || !str.matches(regex)){
                    throw new Exception();
                }
                return str;
           }catch(Exception e){
               System.out.println(errMsg);
            }
        }
    }
}

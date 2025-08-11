
package tool;

import java.util.Scanner;

/*
Inputter: là một cái khuôn 
nhưng anh k dùng cái khuôn này để đúc obj mà 
nhưng hành đọng nhập(nhập số nguyên, số thực, chuỗi ,...)
chưa có ai đứng ra chịu trách nhiệm, nên anh dùng
Inputter này làm người đúng ra chịu trách nhiệm đó
nên là các thứ trong Inputter anh dùng static,
hàm này có ý bao bọc và lưu trữ 
static thuộc tính của khuôn nên k cần tạo obj thì ta vẫn truy 
cập đc, còn khi ta k dùng static thì ta phải tạo thuộc tính thì 
ms truy cập đc nghĩa cái j static là thuộc về class Inputter còn k
thì thuộc về obj của Inputer.mà muốn có obj thì phải tạo 


*/
public class Inputter {
    public static Scanner sc = new Scanner(System.in);
    //2:16:21
    //method này chứa các method hỗ trợ việc nhập chuẩn
    //method: ép nhập số nguyên     |lời mời gọi|nếu nhập sai thì hiện thì cái này
    public static int getAnInteger(String inpMsg, String errMsg){
        System.out.println(inpMsg);
        while(true){
            try{
            int number = Integer.parseInt(sc.nextLine());//nhạp 12(0)
            //number: lưu số nguyên(3)|parseInt:ép kiểu chuổi thành số ng(2)|nextLine:tạo 1 cái chuỗi(1)
            return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }//hàm nhập vào 2 thứ mời ng ta nhập và chửi khi nhập sai
            //in ra chuỗi mời tạo vòng lặp vô tận ví dụ nhâp đng
            //thì return number, nhập saita dùng nén xuống catch để bắt lỗi Exception e
            //và String errMsg in ra cái dòng chửi nó
        }
    }
        //method: ép nhập số nguyên trong khoảng
    public static int getAnInteger(String inpMsg, String errMsg, 
            int lowerBound, int upperBound){
        if(lowerBound > upperBound){//swrap khi gặp sô lớn trc nhỏ sau
            int tmp = lowerBound;
            lowerBound = upperBound;
            upperBound = tmp;
        }
        System.out.println(inpMsg);//mời gọi
        while(true){//lặp vô tận
            try{
            int number = Integer.parseInt(sc.nextLine());//nhập
            if(number < lowerBound || number > upperBound){//if low < num và up > num
                throw new Exception();//dùng lệnh này nến nó xuống catch để chửi nó.
            }//lỗi về logic(tư duy), lỗi sytax(viết sai cấu truc),lỗi runtime(trng qa trình chạy)
            //lỗi này về mặt logic catch k bắt nên mình phải tự nén nó xuống catch
            return number;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    // viết tiếp hàm ép nhập sô thực, sửa 1 tí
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
    //hàm ép nhập số thực trong khoảng,sửa 1 tí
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
                if(str.isEmpty()){//if(str.equals("so j đó"){}
                    throw new Exception();
                }
                return str;
           }catch(Exception e){
               //boolean errMrg;
               System.out.println(errMsg);
            }
        }
    }
    //viết hàm nhập cấm rỗng mà phải theo yêu cầu
    //Dxxx với x là digit(0-9)
    //và khi viết regex thì nên lên web test trc vì viết trực tiép
    //nó sẽ bị lỗi và khi test trên web r thì copy bỏ vào thì nó sẽ thêm
    // một đáu \(exceptcharacter) các từ khóa để thoát khỏi đấu
    //đặc biệt nên ms ok web regex101
    public static String getString(String inpMsg, String errMsg,String regex){
        System.out.println(inpMsg);
        while(true){
           try{
                String str = sc.nextLine();
                if(str.isEmpty() || !str.matches(regex)){
              //nếu chuỗi rỗng chửi, hoặc k khớp vs regex thì chửi
                    throw new Exception();
                }
                return str;
           }catch(Exception e){
               System.out.println(errMsg);
            }
        }
    }
}

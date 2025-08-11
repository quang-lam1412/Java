//regex là gì ?
package runtime;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        //regex là gì ?
        //regex | regular expression | pattern | biếu thức chính quy
        //mẫu cho String noi theo
        
        String str = "SE1234567";
        String regex1 = "^[Ss][Ee]\\d{7}";
        
        System.out.println(str.matches(regex1));
      //1.ký tự cố định
      //kiểm tra xem chuỗi có phải là "name" không ?
        System.out.println(checkString("name", "name"));//true
        System.out.println(checkString("nAme", "name"));//false
      //2.không phân biệt hoa thường (?i): ignoreCase
        System.out.println(checkString("nAme", "(?i)name"));//true
    //I-metcharacter symbol
     //1. 1 ký tự bất kỳ (trừ dấu xuống hàng) '.'
        System.out.println(checkString("mey", "m.y"));//true
        //mey|may|mty|m9y|m y true
        //my false
        
     //2. lập lại ký tự từ 0 -> nhiều lần '*'
        System.out.println(checkString("mery", "m(er)*y"));
        //mererererery true
        //mey false
     //3. lập lại từ 0 -> 1, đc quyền xuất hiện or k  "?"
        System.out.println(checkString("mery", "m(er)?y"));
        //mery | my  true
        //mey| merery false
    //II-Character set (tập ký tự)
      //1. 1 ký tự bất kỳ trong set(tập hợp)  [...]
        System.out.println(checkString("may", "m[abc]y"));
        //may|mby|mcy true
        //my | m9y| mty false
      //2. 1 ký tự bất kỳ khác pt trong set(tập hợp)  [^...] 
        System.out.println(checkString("may", "m[^abc]y"));
        //may|mby|mcy false
        //my | m9y| mty true
      //3.khớp các chữ cái
        //[a-z]   :1 ký tự bất kỳ từ a-z
        //[A-Z]   :1 ký tự bất kỳ từ A-Z
        //[a-zA-Z]:1 ký tự chữ cái hoa thường đều được
      //4.khớp số
        //[0-9]
      //5.giới hạn số lượng ký tự {}
        //{4} : cho lập lại 4 lần
        //{1,4} : cho lập lại từ 1 đến 4 lần
        //{2,} : cho lập lại từ 2 đến nhiều lần
        // * : {0,},lặp bao nhiêu lần cx đc
        // ? : {0,1},lặp từ 0 đến 1 lần
        // + : {1,},lặp 1 đến bao nhiêu cx đc
      //6. group: gom nhóm '()'
      //7. OR: '|'  thằng này đi chung với ()
        System.out.println(checkString("meeey", "m(e{3}|e{5})y"));
        //meeey | meeeeey true
        //meeeey false
    //III-shortHand: cú pháp viết tắt
     //1. khớp chữ cái hoặc số \w -> [a-zA-Z0-9]  \W: phủ định
     //2. khớp số              \d -> [0-9]        \D: phủ định
     //3. space                \s                 \S: phủ định
    
    //Try catch:
        //error compilation: lỗi phát sinh trong quá trình biên dịch
        
        //error runtime:  lỗi phát sinh trong quá trình sử dụng
        
        //error logic
        
        //scanf, pow, sqrt
        //Scanner là class đứng ra chịu trách nhiệm cho các hành động
        //                  nhập
        Scanner sc = new Scanner(System.in);
        //sc thằng chuyên nhập
        
        int age = 0;
        boolean check = true;
        //nhập
        try{
            System.out.println("Nhập tuổi đi: ");
            age = sc.nextInt();
            if(age > 100){
                check = false;
                throw new Exception();
            }
        }catch(Exception e){
            System.out.println("Con chó này");   
            return;
        }finally{//dù nhập đúng hay sai thì nó vẫn chạy
            System.out.println("Ahihi");
        }
        //in kết quả
        System.out.println("Tuổi nè: " + age);
        System.out.println("check " + check);
    }
    //viết thêm một hàm   
    public static boolean checkString(String str, String regex){
        return str.matches(regex);
    }
    
}


























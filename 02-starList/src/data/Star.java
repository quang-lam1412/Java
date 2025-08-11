//cái khuôn đầu tiên tên là Star
//cái khuôn này dùng để làm đúc ra các người nổi tiếng
// và trong số các người nổi tiếng đó có Sơn Tùng
package data;

public class Star {
    //props|field|attribute: thuộc tính
    private String name;
    private int yob;
    public static String gender;
    public String hotSong;
    
    /*chế cái phểu để nhận giá trị từ người dùng và rót
        vào đúng từng khoan tương ứng
    constructor: cái phểu - hàm - method
    1.phểu phải public: để ai cũng có thể dùng được
    2.phểu phải cùng tên class chứa nó
    this: tự truy vấn mình , là class chứa nó
    */
    public Star(String name, int yob, String gender,
                    String hotSong){
        /*cái name(đen)là cái giá trị mình truyền vào cho từng cái name(xanh)
   chữ this nghĩa là cái name màu đen nó(gttv) giúp phân biệt với cái name màu xanh
        (cái ngăn của khuôn), nếu k có chữ this thì 2 cái name đều màu đen,
        nghĩa là đều là giá trị truyền vào*/
        this.name = name;
        this.yob = yob;
        this.gender = gender;
        this.hotSong = hotSong;
    }
    
    //getter và setter
    public String getName(){
        return this.name;
    }
    public void setName(String newName, int pwd){
        if(pwd == 1){
            this.name = newName;
        }
        
    }
    //method
    public void showInfor(){
        System.out.println("Tôi tên "+ name +
                            ", Tôi sinh " + yob +
                            ", Tôi là " + gender +
                            ", HotSong " + hotSong);  
    }
}

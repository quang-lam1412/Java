
package data;
//StudentV1 là cái khuôn đúc sinh viên
//mà sinh này bình thường, k có tính đố kỵ
public class StudentV1 {
    //props
    private String id;
    private String fname;
    private String lname;
    private double score;
    //constructor
    public StudentV1(String id, String fname, String lname, double score) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.score = score;
    }
    //getter
    public String getId() {
        return id;
    }
    //method showInfor
    public void showInfor(){
        String str = String.format("%-10s|%-10s|%-10s|%5.2f",
                                         id, fname, lname, score);
        System.out.println(str);
    }
}


package data;
//StudentV2 là cái khuôn đúc sinh viên có tính đố kỵ
//đúc ra sinh viên có tính đố kỵ
//Comparable: là 1 interface,
//Comparable: là 1 interface có 1 abs method compareTo. khác nhau
//thằng kia chứa method là compare là tui có 2 đối tượng và tui sẽ so sánh
//tui thường đứng giữa, còn comparaTo là tui đi so sánh vs thằng khác
//Comparable: hội những người thích đố kỵ
//              ai tham gia hội này thì phải thể hiện sự đố kỵ
public class StudentV2 implements Comparable<StudentV2>{
    //props
    private String id;
    private String fname;
    private String lname;
    private double score;
    //constructor
    public StudentV2(String id, String fname, String lname, double score) {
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

    //implement của interface
    @Override//          tôi:this so sánh that
    public int compareTo(StudentV2 that) {
        if(this.getId().compareTo(that.getId()) > 0){
            return 1;
        }
        return -1;
    }
}
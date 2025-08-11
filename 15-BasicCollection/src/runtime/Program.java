package runtime;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Program {
    public static void main(String[] args) {
        //playWithArrayList();
        playWithQueue();
        //playWithDeque();
    }
    
    public static void playWithArrayList(){
        /*
            ArrayList là 1 cái mảng xịn dùng để triễn khai
        các abs method của List interface
        
        đặc điểm của arrayList và các mảng thuộc nhà List
        là rất giống arrayPrimitive, khác duy nhất là
        
        arrayPrimitive cố định kích thước
        arrayList kích thước động, cco giản đc
        */
        //arrayPrimitive
        int arrPrimi[] = new int[10];//thiếu 10 thì k ổn,vì đó lầ size
        //rất ọt ẹp, mảng bth lưu đc primitivedatyoe, wrapper,obj
        //không co giản đc
        
        //arrayList
        ArrayList<Integer> arrIntList = new ArrayList<>();
        //Collection k chơi với primitive datatype, chỉ chs vs obj thôi
        //arrayList có tính co giản vì nó là 1 obj nghĩa là nó giữa địa chỉ ở stack và giá trị thì
        // heap nên khi mún tăng giảm chỉ cần nó cắt hoặc thêm sợi dây liên kết(con trỏ) là ok
        // những là v truy xuất châm vs mảng nguyên hủy vì nó k bt vị trí nên nó phải chạy từ đầu đến cuối
        
        List<Integer> arrIntListV2 = new ArrayList<>();
        //khai cha new con
        //.add(value) thêm 1 value vào danh sách
        arrIntList.add(new Integer(3));//wrapper class
        arrIntList.add(new Integer(5));
        arrIntList.add(2);//auto-boxing: là mở hộp bỏ số 2 vô 
                          //auto-unboxing:là mở hộp lấy số 2 vô 
        System.out.println(arrIntList);//[3,5,2]
        //arrIntList:nêu in nó chỉ ra địa chỉ thôi nhưng may
        //này nó tự gọi hàm của toString nên lấy giá trị ra arrIntList.toString()
        ///.clear(): xóa hết pt
        arrIntList.clear();//[]
        
        //.add(index, value): "nhét" value vào vị trí index
        //nhét thì nó chen vô, chứ nó k đè lên 
        arrIntList.add(0, 3);
        arrIntList.add(1, 5);
        arrIntList.add(2, 4);
        arrIntList.add(1, 4);
        //arrIntList = [3 4 5 4] ?
        System.out.println(arrIntList);//[3, 4, 5, 4]
        
        //.addAll(list) "nhét" list vào danh sách
        arrIntListV2.add(9);
        arrIntListV2.add(19);
        arrIntListV2.addAll(1, arrIntList);
        System.out.println(arrIntListV2);//[9, 3, 4, 5, 4, 19]
        /*
        mảng nguyên thủy thủy thì tính toán nhan vì nó có vị trí 
        cần là lấy nhưng arrayList thì thì k phải v vì nó sẽ lưu địa chỉ
        tại stack giá ở heap nên tìm vị trí tính toians thì rất lấu
        
        nhưng về mặt thêm xóa sửa thì mảng co mảng tốt hơn nó chỉ cần thêm
        cắt sợi dây cn trỏ là xng còn mảng nguyên thủy thì nó k muốn xóa, thêm phải
        phải đôn vô đôn ra nguyên mảng nên nó lâu
        */
        
        
        //------
        //anh có 1 arrayPrimitive: chs vs biến bth, vs wrapper
        Integer arrDemo[] = {3,5,7};//auto-boxing
        //có nhu cầu thêm xóa nhiều, mag cùi thì chậm nên ta biến nó thành mảng co giản
        //Arrays.asList() biến arrayPrimitive thành List
        ArrayList<Integer> arrList = new ArrayList<>(Arrays.asList(arrDemo));
        //arrList là phiên bản List của arrDemo
    
        //.toArray() biến List thành arrayPrimitive
        Integer[] numList = new Integer[arrList.size()];//sao ở đây là size mà k phải length vì mảng xin thì nó k có lenth
        arrList.toArray(numList);
        //numList là arrayPrimitive của arrList
        //numList k dùng sout được vì k có toString--------------------------------------------------------------------------------------------------------------------------------------------
        
        
        //method của List
        //.get(index) lấy pt ở vị trí index
        //arrList[3,5,7]
        System.out.println(arrList.get(1));//5
        
        //.set(index, newValue) "gán" newValue vào vị trí index
        arrList.set(1, 9); //arrList = [3, 9, 7]
        
        //swap vị trí từ 0 và 2 đi
        Integer tmp = arrList.get(0); //lưu số 3
        arrList.set(0, arrList.get(2));//gán 7 vào vị trí 0
        arrList.set(2, tmp);//arrList = [7, 9, 3]
        
        
        
        //---------------
        //Iterable: tính khả duyệt(tính khả lập),khả năng lập tự lặp lại, và duyệt 1 dòng for
        //iterator: là 1 object có khả năng tự định nghĩa 1 trình
        //      tự và giá trị có thể trả về tiếp theo trc khi kết thúc, mỗi khi gọi nó sẽ làm 1 lần chứ k làm hết
        //tóm lại là nó sẽ định nghĩa số tiếp theo nó trả ra. gọi nó 1 lần đưa số true nhng nó định nghĩa số 9 
        //r nó ết thúc đợi mình  goi nó tiếp theo
        //ứng dụng fore nó k có khởi đầu kết thúc nên nó sẽ dùng cái này mỗi khi nó
        //kêt thúc nó định nghĩa tiếp theo nếu false thì nó k làm nx k thì cứ next
        Iterator<Integer> it = arrList.iterator();
        System.out.println(it.hasNext());//true
        System.out.println(it.next());//7
        System.out.println(it.next());//9
        System.out.println(it.next());//3
        //System.out.println(it.next());//sai vì hết r
        //HOF: high order funct
        //callback , closure, currying, lexicalScoping
        
        //.remove(index( xóa phần tử vị trí nào đó
        arrList.remove(1);// xóa số 0
        //.removeAll(List) xóa hết các pt nào có trong list
        //.size()
        //.clone()sao chép tạo ra 1 mảng khác có cùng pt, kích thước, dung lượng
        //deepCopy : copy cắt hết dây mơ rễ má
        //shallowCopy : copy mà cắt k hết thì bị domino, tạo ra 2 chàng trỏ 1 nàng
        //arrList = [7,3]
        ArrayList<Integer> arrClone = (ArrayList)arrList.clone();
        //arrClone là clone của arrLisst
        arrClone.set(0, 15);//arrList có ảnh hưởng k ?
                            //arrClone[15,3]
                            //arrList[7,3]
        
        
        
        //.contain(key) tìm key(boolean)
        //notifyCapacity(): xem giới hạn lưu trữ
        //trimToSize(): hạ giới hạn đến đúng kích thước thật
        //indexOf(key) tìm key(cho index)
        //isEmpty : có rỗng hay k?
    }

    public static void playWithQueue(){
        //LinkedList là class triễn khai của Queue interface
        Queue<Integer> numList = new LinkedList<>();
        //queue: head [] tail
        //add và offer đều là nhét nhưng
        //.add(value) là con của collection nhét value vào danh sach (nhét ok thìtrue|k đc thì lỗi illegalEx)
        //.offer(value)và dành riêng cho queue nền nhét value vào đầu tail(true|false)
        //ng ta sẽ dùng offer trng môi trng người dùng nghĩa là khi ta có bỏ hàng
        //nó đây qa(hàng đợi ful) thì trả ra true false để báo. Còn add dùng trng môi trường dev
        //ví dụ có ai tấn công vào hàng đợi thì ta sẽ báo illegalEx lỗi lun. nhưng ưu tiên offer
        numList.add(3);
        numList.offer(1);
        numList.add(5);
        numList.offer(4);
        //Queuek sài đc theo cách này .add(index,value) đc
        //vì đó là hàng đợi , xài v là chen hàng đó
        System.out.println(numList);//head[3 1 5 4]tail,ta k lấy số 1,5 đc
        //ta phải thêm cuối và lấy ở đâu. vì thế trng Queue k có get và set
        //vì k thể lấy pt ở vị trí bất kỳ ra đc
        
        //xem
        //.element() "xem" pt đầu tiên của danh sách(head)(pt|nullPointerEx) này của collection
        //.peek() "xem" pt đầu tiên của danh sách (head) (pt|null) này của queue
        System.out.println(numList.peek());//3
        System.out.println(numList.peek());//3
        
        //lấy ra 
        //.remove() "lấy" pt ra khỏi hàng đợi (pt| nullPointerEx) này của collection
        //.poll() "lấy" pt ra khỏi hàng đợi(pt| null) này của queue
        System.out.println(numList.remove());//3  [1 5 4]
        System.out.println(numList.poll());//1   [5 4]
        
        //khi dùng Queue thì người ta thường k quan tâm là đang lưu gì
        //đang có bao nhiêu pt, ng ta chỉ quan tâm giải quyết thằng đâu tiên 
        //r tới thằng tiếp theo mà thôi
        numList.offer(5);
        numList.offer(8);
        numList.offer(9);
        //numList [5 4 5 8 9
        while(true){
            Integer tmp = numList.poll(); //lấy ra thằng đầu tiên của hàng
            if(tmp == null) break;
            //do something
            System.out.println("Ahihi" + tmp);
        }
        
        //numList = []
        
        //PriorityQueue
        //PriorityQueue:là class triển khaicuar Queue
        //nên giống queue hoàn toàn
        //điểm đặc biệt là nó có sự ưu tiên
        //nhỏ trc lớn sau
        //PriorityQueue class khai triễn từ Queue Interface
        
        Queue<Integer> numListV2 = new PriorityQueue<>();
        numListV2.offer(3);
        numListV2.offer(1);
        numListV2.offer(5);
        numListV2.offer(9);
        numListV2.offer(2);
        //số bé ở đầu
        System.out.println(numListV2);//[1 2 5 9 3]
        System.out.println(numListV2.poll());//1
        System.out.println(numListV2.poll());//2
        System.out.println(numListV2.poll());//3
        System.out.println(numListV2.poll());//5
        
        //nếu mà em cần 1 hàng đợi có giới hạn số lượng
        //3 ng thì ArrayBlockingQueue(này k phải hàng đợi ưu tiên nên k sắp xếp)
        Queue<Integer> numListV3 = new ArrayBlockingQueue<>(3);
        numListV3.offer(2);
        numListV3.offer(1);
        numListV3.offer(3);
        numListV3.offer(4);//add(true|illegal)  offer(true|false)
        System.out.println(numListV3);//[2 1 3]
        
        
    }

    public static void playWithDeque(){
        //ArrayDeque là class khai triễn của Deque interface, demo 
        //Deque thông qua ArrayDeque
        Deque<Integer> numList = new ArrayDeque<>();
        //front"First" [ ] "Last"rear
        //thêm:
        //.add(collection , .addLast(của Deque), .offer(queue), .offerLast(của Deque) nhét vào rear
        numList.add(4);
        numList.addLast(3);
        numList.offer(2);
        numList.offerLast(1);
        //.addFirst , .offerFirst nhét vào front(đầu)
        numList.addFirst(9);
        numList.offerFirst(7);
        
        System.out.println(numList);
        //xem
        //.getFirst | .peekFirst xem ở front(đầu)
        System.out.println(numList.getFirst());//9
        System.out.println(numList.peekFirst());//9
        //.getLast  | .peekLast xem ở rear
        System.out.println(numList.getLast());//1
        System.out.println(numList.peekLast());//1
        //lấy ra
        //.removeFirst| .pollFirst lấy pt ở front ra ngoài
        //.removeLast| .pollLast lấy pt ở rear ra ngoài
        
        System.out.println(numList);//front[7 9 4 3 2 1 ]rear
        
        //ArrayDeque thay thế cho Queue
        //front-rear                (lấy)head-tail(thêm)
        //thêm: .offerLast()
        //xem:  .peekFirst()
        //lấy, xóa:  .pollFirst()
     
        //ArrayDeque thay thế cho Stack(LIFO) và front ra front
        //Thêm: .offerFirst()
        //xem:  .peekFirst()
        //lấy,xóa:  .pollFirst()
        
    }
}
/*1:41:18
iterable là interface: tính khả lập và tính khả duyệt: có thằng này ms chạy for đc, này hổ trợ cho mảng
và cái fore mà k có khởi đầu và kết thúc thì nó chạy bằng cái iterable này và iterable cx là tiền thân của collection
collection là con của iterable. những collection nó cx kế thừa chưa có bỗ sung code
nên collection cx là interface lun. 
Collection: bộ sưu tập, chuyên sưu tập những chiếc mảng đặc biệt, có 4 đứa cn
1 list: là cái mảng bth mình hc, bỏ vô thế nào thì ra y v, k bị xáo trộn, cho phép trùng lập
cho phép thêm xóa sửa, nó cx có khả nag co giản

2 queue: là 1 hàng đợi first in - first out vào trc ra trc vào sau ra sau, và mình lấy đc thằng giữa
ví dụ 5 thằng thì k thể lấy số 3 đc. ta chỉ nhét ở cuối va lấy ở đầu thoi.(dequeue ngược lai), cho trùng lập

3 set: không cho trug lập ví dụ bỏ hai số 3 thì nó sẽ mất 1 số nên là khi mất nó sẽ bị sáo trộn vị trí
nên k lấy phần tử dựa trên index: vì bị sáo trộn nên k bt vị trí


ta học ArrayList:

Vector(con ghẻ): cùi nhất so vs 2 a em nó 

Tại soa ta phải dùng fameWork collection:
ví dụ sưa cần 1 mảng thì ngta phải tự viết rất mệt  nhưng giờ thì không cần vì có sẵn
dành cho những k k cần đào ssau về cấu trúc dữ liễu. và sưa tự viết nên
code khác nhau nên k đồng hóa đc giờ thì ai cx giống.

*/









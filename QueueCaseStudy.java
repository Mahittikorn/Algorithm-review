import java.util.LinkedList;
import java.util.Queue;

public class QueueCaseStudy {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        queue.add("P001");
        queue.add("P002");
        queue.add("P003");
        queue.add("P004");
        queue.add("P005");

        System.out.println("ผู้ป่วยในคิวเริ่มต้น:");
        System.out.println(queue);


        System.out.println("\nเรียกผู้ป่วย:");

        for (int i = 0; i < 2; i++) {
            if (!queue.isEmpty()) {
                System.out.println("ให้บริการ " + queue.remove());
            } else {
                System.out.println("ไม่มีผู้ป่วยในคิว");
            }
        }

    
        queue.add("P006");
        queue.add("P007");

    
        System.out.println("\nผู้ป่วยคนถัดไป: " + queue.peek());

      
        System.out.println("จำนวนผู้ป่วยที่รอ: " + queue.size());

     
        System.out.println("\nสถานะ Queue:");
        System.out.println(queue);

    
        if (queue.isEmpty()) {
            System.out.println("Queue ว่าง");
        } else {
            System.out.println("Queue ยังมีผู้ป่วยรออยู่");
        }
        // อธิบาย FIFO คือ ผู้ป่วยที่เข้าคิวก่อน จะได้รับบริการก่อน
    }
}
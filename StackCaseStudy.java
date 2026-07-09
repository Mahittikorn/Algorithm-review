import java.util.Stack;

public class StackCaseStudy {
    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();


        stack.push("Type Data");
        stack.push("Type Structure");
        stack.push("Delete Structure");
        stack.push("Type Algorithm");
        stack.push("Type Java");

       
        System.out.println("คำสั่งทั้งหมดใน Stack:");
        System.out.println(stack);

  
        System.out.println("\nUndo:");

        for (int i = 0; i < 2; i++) {
            if (!stack.isEmpty()) {
                String undo = stack.pop();
                System.out.println("Undo คำสั่ง: " + undo);
            } else {
                System.out.println("Stack ว่าง ไม่สามารถ Undo ได้");
            }
        }

    
        System.out.println("\nStack หลังจาก Undo:");
        System.out.println(stack);


        if (stack.isEmpty()) {
            System.out.println("Stack ว่าง");
        } else {
            System.out.println("Stack ยังมีข้อมูล");
        }
        // อธิบาย LIFO คือ คำสั่งล่าสุดที่เพิ่มเข้ามา จะถูกนำออกก่อนเสมอ
    }
}
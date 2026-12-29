public class MainTask1 {
    public static void main(String[] args) {
        OldNumberStack s = new OldNumberStack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.set(0, 99); // changes the bottom number
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop()); // 99 instead of 1
    }
}

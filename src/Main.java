//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        ArrayStack<String> test = new ArrayStack<>();
//        test.push("hiii");
//        test.push("tw8wqsg");
//
//        System.out.println(test.peek());
//        test.clear();
//        System.out.println(test.peek());



        ArrayQueue<String> test2 = new ArrayQueue<>();
        test2.enqueue("1234");
        test2.enqueue("5678");



       System.out.println(test2.size());
        System.out.println(test2.front());

        test2.dequeue();
        System.out.println(test2.front());
        System.out.println(test2.size());
        System.out.println(test2.isEmpty());

        test2.clear();

        System.out.println(test2.front());
        System.out.println(test2.size());
        System.out.println(test2.isEmpty());
    }
}
package pract6;

public class StackOnQueueTest {
    public static void main(String[] args) {
        StackOnQueue stack = new StackOnQueue();
        stack.push(10);
        stack.push(20);

        System.out.println("Вершина без удаления: " + stack.top());
        System.out.println("Удалили вершину: " + stack.pop());
        System.out.println("Стек пуст: " + stack.empty());
        System.out.println("Оставшиеся элементы: " + stack);
    }
}

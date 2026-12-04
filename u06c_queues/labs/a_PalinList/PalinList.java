import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {

    public static boolean isPalin(String list) {
        if (list == null || list.trim().isEmpty()) {
            return true;
        }

        Queue<String> queue = new LinkedList<>();
        Stack<String> stack = new Stack<>();

        String[] tokens = list.trim().split("\\s+");

        for (String token : tokens) {
            queue.add(token);
            stack.push(token);
        }

        while (!queue.isEmpty()) {
            if (!queue.remove().equals(stack.pop())) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPalinStackOnly(String list) {
        if (list == null || list.trim().isEmpty()) {
            return true;
        }

        Stack<String> stack = new Stack<>();
        String[] tokens = list.trim().split("\\s+");

        for (String token : tokens) {
            stack.push(token);
        }

        for (String token : tokens) {
            if (!token.equals(stack.pop())) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPalinDequeOnly(String list) {
        if (list == null || list.trim().isEmpty()) {
            return true;
        }

        Deque<String> deque = new LinkedList<>();
        String[] tokens = list.trim().split("\\s+");

        for (String token : tokens) {
            deque.addLast(token);
        }

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }

        return true;
    }
}

package DSA2.StacksDS.PostFixConversion;
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        String input = "10 + 3 / 4 * 2 - 5 * 2";
        //"10 * 3 + 4"
        System.out.println (convertToPostFix(input));
    }

    public static String convertToPostFix (String A) {
        String result = "";

        Stack<String> stack = new Stack<>();

        HashMap<String, Integer> dependency = new HashMap<>();
        dependency.put("-", 0);
        dependency.put("+", 1);
        dependency.put("*", 2);
        dependency.put("/", 3);

        String[] arr = A.split(" ");
        for (int i=0; i<arr.length; i++) {
            
            if (arr[i].matches("[0-9]+")) {
                result += arr[i]+" ";
            } else if ("+-*/".contains(arr[i])) {
                if (stack.isEmpty()) {
                    stack.push(arr[i]);
                } else if (dependency.get(arr[i]) >= dependency.get(stack.peek())) {
                    stack.push(arr[i]);
                } else if (dependency.get(arr[i]) < dependency.get(stack.peek())) {
                    result += stack.pop()+" ";
                    stack.push(arr[i]);
                }
            }
        }

        while (!stack.isEmpty()) {
            result += stack.pop()+" ";
        }

        return result;
    }

}

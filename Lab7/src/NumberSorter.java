import java.util.Stack;


public class NumberSorter {

    public void sort(int[] numbers) {
        sort(numbers, true);
    }

    
    public void sort(int[] numbers, boolean ascending) {
        // The source stack, from which the numbers are popped
        Stack<Integer> srcStack = new Stack<Integer>();

        // The dest stack, to which the numbers are pushed
        Stack<Integer> destStack = new Stack<Integer>();

        // Add the initial array of numbers to the source stack
        for (int number : numbers) {
            srcStack.push(number);
        }

        // Outer loop: continues until all elements are moved to destStack
        while (srcStack.size() > 0) {
            int next = srcStack.pop();

            // Inner loop: moves elements back to srcStack if they are out of order
            if (ascending) {
                while (destStack.size() > 0 && destStack.peek() > next) {
                    srcStack.push(destStack.pop());
                }
            } else {
                while (destStack.size() > 0 && destStack.peek() < next) {
                    srcStack.push(destStack.pop());
                }
            }

            // Place the current element in its correct sorted position
            destStack.push(next);
        }

        // Print all numbers on destStack
        System.out.println(destStack);
    }
}


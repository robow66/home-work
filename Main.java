public class main {
            public static void main(String[] args) {
                // Create a stack of Integer type
                ArrayStack<Integer> numberStack = new ArrayStack<>(2);

                // Push elements into the stack
                numberStack.push(23);
                numberStack.push(44);
                numberStack.push(41);

                // Display all elements
                numberStack.display();

                System.out.println("-----------------------");

                // Remove the top element
                int removedElement = numberStack.pop();
                System.out.println("Removed element: " + removedElement);

                // Peek the top element
                System.out.println("The last element: " + numberStack.peek());

                // Show stack size
                System.out.println("The size of the stack: " + numberStack.size());

                // Check if empty
                System.out.println("Check if it is empty: " + numberStack.isEmpty());
            }
        }

}
}
class Stack {
    Object[] stackArray;
    int maxSize;
    int top;

    public Stack(int maxSize) {
        this.maxSize = maxSize;
        stackArray = new Object[maxSize];
        top = -1;
    }

    public static void main(String[] args) {
        Stack intStack = new Stack(5);

        intStack.stackArray[++intStack.top] = 10;
        intStack.stackArray[++intStack.top] = 20;
        intStack.stackArray[++intStack.top] = 30;

        if (intStack.top != -1) {
            System.out.println("Top element: " + intStack.stackArray[intStack.top]);
        } else {
            System.out.println("Stack is empty.");
        }

        if (intStack.top != -1) {
            int poppedElement = (int) intStack.stackArray[intStack.top--];
            System.out.println("Popped element: " + poppedElement);
        } else {
            System.out.println("Stack is empty. Cannot pop.");
        }

        if (intStack.top != -1) {
            System.out.println("Top element after pop: " + intStack.stackArray[intStack.top]);
        } else {
            System.out.println("Stack is empty.");
        }
    }
}


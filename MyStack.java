class MyStack{
    int max=5;
    int [] stack=new int[max];
    int top=-1;
    void push(int value){
        if(top==max-1){
            System.out.println("stack overflow"+value);


        }
        else{
            top++;
            stack[top]=value;
            System.out.println(value+"pushed in stack");
        }
    }
    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! Stack is empty");
        } else {
            System.out.println(stack[top] + " popped from stack");
            top--;
        }
    }
    void peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element is: " + stack[top]);
        }
    }
    public static void main(String[] args) {

        MyStack s = new MyStack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.peek();

        s.pop();

        s.peek();
    }
}
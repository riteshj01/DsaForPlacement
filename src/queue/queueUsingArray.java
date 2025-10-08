package queue;

public class queueUsingArray {
    int size;
    int capacity;
    int front;
    int rear;
    int peek;
    boolean isEmpty;
    int[] queue;

    public queueUsingArray(int capacity){
        queue = new int[capacity];
        this.capacity = capacity;
        size=0;
        rear=front=-1;


    }
    public boolean isEmpty() {
        if (front == -1) {
            System.out.println("queue is empty");
            return true;
        } else {
            return false;
        }

    }
    public boolean isFull(){
        if(rear==capacity-1){
            System.out.println("your queue is full");
            return true;
        }else {
            return false;
        }
    }
    public int peek(){
        if(isEmpty()){
            System.out.println("your queue is empty");
            return -1;
        }else {
            return queue[front];
        }
    }
    public void enqueue(int val){
       if(isFull()){
           System.out.println("your queue is full");
           return;

        }if(isEmpty()){
           front=0;
           rear=0;
        }

         else{
           rear++;
        }
       queue[rear]=val;

    }
    public int dequeue(){

        if(isEmpty()){
            System.out.println("your queue is empty");
            return -1;
        }
        int val = peek();
        if(front==rear) {
            front=-1;
            rear=-1;
        }else {
            front++;
        }
        return val;
    }
}

package Session5;

class EvenThread extends Thread {
    //override the method with my for loop and the if statement to print even numbers 
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("Even: " + i);
            }
        }
    }
}

class OddThread extends Thread {
    //also ovveride the run method with my for loop and the if statement to print odd numbers
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println("Odd: " + i);
            }
        }
    }
}

public class EvenOdd {
    public static void main(String[] args) {
        //create two threads fr even and odd numbers 
        Thread even = new EvenThread();
        Thread odd = new OddThread();
        //start the thread tnx
        even.start();
        odd.start();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Hung
 */
public class ThreadTesting implements Runnable{
    int type;
    
    public ThreadTesting(int type){
        this.type = type;
    }
    
    @Override
    public void run() {
        switch (type) {
            case 1:
                        System.out.println("Hi");
                break;
            default:
                        System.out.println("Yo");
        }

    }
    
    public static void main(String args[]){  
    ThreadTesting m1 = new ThreadTesting(1);
    ThreadTesting m2 = new ThreadTesting(2);
    
    Thread t1 = new Thread(m1);
    Thread t2 = new Thread(m2);// Using the constructor Thread(Runnable r)  
    t2.start();  
    }    


}

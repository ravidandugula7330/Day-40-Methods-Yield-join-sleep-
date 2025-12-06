package com.codegnan.MultiThreading;

public class RunnableApproachDemo_main {

/*	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName()+ "----"+Thread.currentThread().getPriority());
	Runnable r=new MyRunnable();
	Thread t=new Thread(r);
	System.out.println(t.getName()+ "----"+t.getPriority());
	//setting own names
	t.setName("mahesh");
	t.setPriority(7);
	System.out.println(t.getName()+ "----"+t.getPriority());
	}*/
	
	
	
	
	//Yield example 
	
	/*public static void main(String[] args) {
		
		Runnable r=new MyRunnable();
		Thread t=new Thread(r);
		t.start();
		for(int i=0;i<10;i++) {
			System.out.println("main Thread");
		}
	}*/
	
public static void main(String[] args) {
		
		Runnable r=new MyRunnable();
		Thread t=new Thread(r);
		t.start();
		try {
			t.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(int i=0;i<10;i++) {
			System.out.println("main Thread");
		}
	}
}

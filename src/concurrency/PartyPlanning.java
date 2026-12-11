package concurrency;


public class PartyPlanning {
	
	public static Object lock1 = new Object();
	public static Object lock2 = new Object();
	public static Object lock3 = new Object();
	public static Object lock4 = new Object();
	public static Object lock5 = new Object();




	

	/*
	 * Fred is trying to plan a party for all 5 of his friends, however last 
	 * night they all got into a big argument, and now some of his friends are
	 * mad at each other and dont want to see each other, oh no! what will Fred 
	 * do?? 
	 * Fortunately for Fred, he is an expert java programmer who has decided to
	 * model which of his friends he can invite at the same time by writing a 
	 * java program using threads and concurrency and adding synchronization so
	 * that if two friends refuse to see each other, then only one of their
	 * corresponding threads can run.
	 * Unfortunately for Fred, he is very busy making party planning preparations
	 * so he has left you to do the rest of the work for him. He has already 
	 * created new classes for each of his friends (treating his friends as 
	 * objects by putting them inside of a java program may be one of the reasons
	 * he only has 5 friends, but that is besides the point).  He also created
	 * a run method for each of his 5 friends' classes and a main method which 
	 * creates the new objects and runs them. 
	 * 
	 * Your job is to add synchronized blocks to different friend class methods 
	 * so that the following conditions hold. There are lock objects provided as 
	 * fields, you may want to rename them, create more, or not use all of them.
	 * After adding your synchronized blocks, try running your code to see if it
	 * works properly, you may need to run your code multiple times to see all 
	 * possible outputs. 
	 * 1. Bob and Alice do not want to see each other
	 * 2. Alice and Cathy do not want to see each other
	 * 3. Dan is chill, he is happy to see anyone and everyone is happy to see 
	 * 	  Dan (be like Dan)
	 * 4. Edna and Bob do not want to see each other
	 * 
	 * Think of these conditions in terms of RSVPS, where when Bob rsvps yes, he 
	 * gets a lock on some variable and then other threads can see that
	 * lock / RSVP and will not print if Bob has the lock / has RSVPd yes
	 * 
	 * Note this code is different than other concurrency code you write, because
	 * in addition to the order of threads being different, it is possible and 
	 * in fact expected that not each of the threads will run.
	 */
	public static void main(String[] args) {
		Alice alice = new Alice();
		Bob bob = new Bob();
		Cathy cathy = new Cathy();
		Dan dan = new Dan();
		Edna edna = new Edna();
		
		alice.start();
		bob.start();
		cathy.start();
		dan.start();
		edna.start();
		
		
		
		//assume that any threads will either start within 1 second or will
		//have been locked out
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			
		}
		
		//this forcefully exits the program and any threads that may still be 
		//running are stopped
		System.exit(0);
		
	}
	
	public static class Alice extends Thread{

		/*
		 * very important method by which Alice attends Fred's Party
		 */
		public void run(){
			RandomDelay.randomDelay(100);
			
			//add your synchronized block around all of this code
			RandomDelay.randomDelay(100);
			System.out.println("Alice is attending");
			try {
				//hold onto lock until main thread exits
				Thread.sleep(10000);
			} catch (InterruptedException e) {
			}

			
		}
	}
	
	public static class Bob extends Thread{

		/*
		 * very important method by which Bob attends Fred's Party
		 */
		public void run(){
			RandomDelay.randomDelay(100);
			
			//add your synchronized block around all of this code
			RandomDelay.randomDelay(100);
			System.out.println("Bob is attending");
			try {
				//hold onto lock until main thread exits
				Thread.sleep(10000);
			} catch (InterruptedException e) {
			}

			
		}
	}
	public static class Cathy extends Thread{

		/*
		 * very important method by which Cathy attends Fred's Party
		 */
		public void run(){
			RandomDelay.randomDelay(100);
			
			//add your synchronized block around all of this code
			RandomDelay.randomDelay(100);
			System.out.println("Cathy is attending");
			try {
				//hold onto lock until main thread exits
				Thread.sleep(10000);
			} catch (InterruptedException e) {
			}

			
		}
	}
	
	public static class Dan extends Thread{

		/*
		 * very important method by which Dan attends Fred's Party
		 */
		public void run(){
			RandomDelay.randomDelay(100);
			
			//add your synchronized block around all of this code
			RandomDelay.randomDelay(100);
			System.out.println("Dan is attending");
			try {
				//hold onto lock until main thread exits
				Thread.sleep(10000);
			} catch (InterruptedException e) {
			}

			
		}
	}
	
	public  static class Edna extends Thread{

		/*
		 * very important method by which Edna attends Fred's Party
		 */
		public void run(){
			RandomDelay.randomDelay(100);
			
			//add your synchronized block around all of this code
			RandomDelay.randomDelay(100);
			System.out.println("Edna is attending");
			try {
				//hold onto lock until main thread exits
				Thread.sleep(10000);
			} catch (InterruptedException e) {
			}

			
		}
	}

}

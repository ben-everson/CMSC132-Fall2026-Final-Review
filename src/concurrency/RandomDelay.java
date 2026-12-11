package concurrency;

//Dont look at me, im shy

public class RandomDelay {
	public static void randomDelay(int milliseconds) {
		try {
			Thread.sleep((int) (Math.random() *
			milliseconds));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
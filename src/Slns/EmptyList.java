package Slns;

public class EmptyList implements PolymorphicList{

	/*
	 * Inserts data at the FRONT of the list and returns the resulting list
	 */
	public NonEmptyList insert(int data) {
		return new NonEmptyList(data, this);
	}

	/*
	 * Returns the sum of all of the data fields of the list
	 */
	public int sum() {
		return 0;
	}

	/*
	 * Returns a new list containing the first num elts if they exist,
	 * otherwise the whole list
	 */
	public PolymorphicList getFirstXElts(int num) {
		return new EmptyList();
	}

	/*
	 * Returns the index of the maximum value in the list, or -1 since this
	 * list is empty
	 */
	public int maxIndex() {
		return -1;
	}

	public int maxIndexFrom(int index, int bestIndex, int bestValue) {
		// reached the end: whatever was best so far is the answer
		return bestIndex;
	}

	public String elements() {
		return "";
	}

	@Override
	public String toString() {
		return "[]";
	}
}

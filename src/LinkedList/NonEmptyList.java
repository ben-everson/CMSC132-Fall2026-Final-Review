package LinkedList;

public class NonEmptyList implements PolymorphicList{

	private final int data;
	private final PolymorphicList rest;

	public NonEmptyList(int data, PolymorphicList rest) {
		this.data = data;
		this.rest = rest;
	}

	/*
	 * Inserts data at the FRONT of the list and returns the resulting list
	 */
	public NonEmptyList insert(int data) {
		throw new UnsupportedOperationException("Not implemented yet");
	}

	/*
	 * Returns the sum of all of the data fields of the list
	 */
	public int sum() {
		throw new UnsupportedOperationException("Not implemented yet");
	}

	/*
	 * Returns a new list containing the first num elts if they exist,
	 * otherwise the whole list
	 */
	public PolymorphicList getFirstXElts(int num) {
		throw new UnsupportedOperationException("Not implemented yet");
	}

	/*
	 * Returns the index of the maximum value in the list (the first
	 * occurrence if there are ties)
	 */
	public int maxIndex() {
		throw new UnsupportedOperationException("Not implemented yet");
	}

}

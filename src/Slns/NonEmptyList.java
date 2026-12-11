package Slns;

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
		return new NonEmptyList(data, this);
	}

	/*
	 * Returns the sum of all of the data fields of the list
	 */
	public int sum() {
		return data + rest.sum();
	}

	/*
	 * Returns a NEW list containing the first num elts if they exist, if there
	 * are less than num elts, then the entire list is returned
	 */
	public PolymorphicList getFirstXElts(int num) {
		PolymorphicList result;
		if (num <= 0) {
			result = new EmptyList();
		} else {
			// keep this element, then take num - 1 more from the rest
			result = new NonEmptyList(data, rest.getFirstXElts(num - 1));
		}
		return result;
	}

	/*
	 * Returns the index of the maximum value in the list (the first
	 * occurrence if there are ties)
	 */
	public int maxIndex() {
		// this element is at index 0 and is the best so far
		return rest.maxIndexFrom(1, 0, data);
	}

	public int maxIndexFrom(int index, int bestIndex, int bestValue) {
		// strictly greater, so ties keep the earlier index
		if (data > bestValue) {
			bestIndex = index;
			bestValue = data;
		}
		return rest.maxIndexFrom(index + 1, bestIndex, bestValue);
	}

	
	/*
	 * used for testing
	 */
	public String elements() {
		String result = String.valueOf(data);
		String others = rest.elements();
		if (!others.isEmpty()) {
			result = result + ", " + others;
		}
		return result;
	}

	@Override
	public String toString() {
		return "[" + elements() + "]";
	}

}

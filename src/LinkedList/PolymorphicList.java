package LinkedList;

public interface PolymorphicList {

	/*
	 * This method should insert data at the FRONT of the list and return the
	 * resulting list. The list is immutable, so the original list object is
	 * left unchanged.
	 */
	public NonEmptyList insert(int data);

	/*
	 * This method should return the sum of all of the data fields of the
	 * polymorphic linked list
	 */
	public int sum();

	/*
	 * This method should return a new polymorphic linked list containing
	 * the first num elts if they exist. If there are fewer than num elts
	 * then the whole list should be returned. If num is 0 or negative the
	 * result is an empty list.
	 */
	public PolymorphicList getFirstXElts(int num);

	/*
	 * This method should return the index of the maximum value in the
	 * polymorphic linked list, or -1 if the list is empty. If the maximum
	 * occurs more than once, return the index of its first occurrence.
	 * Hint: you will want a helper method. Declare it in this interface too
	 * so that it can be called on the rest of the list, and have it carry
	 * along extra information such as the current index and the largest value
	 * seen so far.
	 */
	public int maxIndex();
}

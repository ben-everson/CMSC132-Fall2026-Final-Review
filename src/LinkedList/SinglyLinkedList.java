package LinkedList;

import java.util.Set;

public class SinglyLinkedList {

	private Node head;

	private static class Node{

		Object data = null;
		Node next = null;
	}

	/*
	 * You do not need to change the helpers below. They are for building and
	 * printing a list so you can test your methods.
	 */

	// Adds data to the END of the list
	public void add(Object data) {
		Node newNode = new Node();
		newNode.data = data;
		if (head == null) {
			head = newNode;
			return;
		}
		Node curr = head;
		while (curr.next != null) {
			curr = curr.next;
		}
		curr.next = newNode;
	}

	// Prints like [a, b, c]
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		for (Node curr = head; curr != null; curr = curr.next) {
			sb.append(curr.data);
			if (curr.next != null) {
				sb.append(", ");
			}
		}
		return sb.append("]").toString();
	}

	/*
	 * This method should operate on the current list object by
	 * splitting it down the middle. The first (n+1) / 2 elements
	 * (using integer division) should be left in the original list
	 * and the rest of the elements should be removed from the current
	 * list and returned as part of the new list. For example:
	 * current length -> current list length + returned list length
	 * 0 -> 0 + 0
	 * 1 -> 1 + 0
	 * 2 -> 1 + 1
	 * 3 -> 2 + 1
	 * 4 -> 2 + 2
	 * ...
	 * Your method should be efficient, meaning that to get full credit
	 * you may only iterate through the list ONCE. In addition you may not
	 * create any new nodes at all in your method.
	 */
	public SinglyLinkedList splitList() {

		throw new UnsupportedOperationException("Not implemented yet");
	}

	/*
	 * This method should operate on the current list object by
	 * finding the nodes at index1 and at index2 and swapping
	 * their data.
	 * If either index is outside the bounds of the list then the method
	 * should not modify the list.
	 * Your method should be efficient, meaning that to get full credit
	 * you may only iterate through the list ONCE. In addition you
	 * may not create any new nodes at all in your method.
	 */
	public void swapElts(int index1, int index2) {
		throw new UnsupportedOperationException("Not implemented yet");

	}

	/*
	 * This method should return a set of Objects containing the
	 * elements between indices a and b inclusive. If a is before the
	 * start of the list or if b is after the end of the list, treat
	 * this as if a is 0 and b is the index of the last node in the list.
	 * If a > b then an empty set should be returned.
	 * Your method should be efficient, meaning that to get full credit
	 * you may only iterate through the list ONCE. In addition you
	 * may not create any new nodes at all in your method.
	 * Also, the set returned by this method should have absolutely
	 * NO DUPLICATE ELEMENTS (this may or may not happen naturally)
	 */
	public Set<Object> subSet(int a, int b){
		throw new UnsupportedOperationException("Not implemented yet");

	}

}

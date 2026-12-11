package Slns;

import java.util.HashSet;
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
		} else {
			Node curr = head;
			while (curr.next != null) {
				curr = curr.next;
			}
			curr.next = newNode;
		}
	}

	// Prints like [a, b, c]
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node curr = head;
		while (curr != null) {
			sb.append(curr.data);
			if (curr.next != null) {
				sb.append(", ");
			}
			curr = curr.next;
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

		SinglyLinkedList res = new SinglyLinkedList();
		// an empty list has nothing to split, so res stays empty
		if (head != null) {
			// middle moves one node at a time and end moves two, so when end
			// runs off the list, middle is the last node of the first half
			Node middle = head;
			Node end = head.next;

			while (end != null && end.next != null) {
				middle = middle.next;
				end = end.next.next;
			}

			res.head = middle.next;
			middle.next = null;
		}
		return res;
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
		int index = 0;
		Node curr = head;

		Node first = null;
		Node second = null;

		while (curr != null) {
			if (index == index1) {
				first = curr;
			}

			if (index == index2) {
				second = curr;
			}

			curr = curr.next;
			index++;
		}

		if (first != null && second != null) {
			// Swap the data fields.
			Object temp = first.data;
			first.data = second.data;
			second.data = temp;
		}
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
		Set<Object> result = new HashSet<>();

		int index = 0;
		Node curr = head;

		while (curr != null) {
			if (index >= a && index <= b) {
				result.add(curr.data);
			}

			curr = curr.next;
			index++;
		}

		return result;
	}

}

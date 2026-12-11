package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import LinkedList.SinglyLinkedList;

class SinglyLinkedListTest {

	private static SinglyLinkedList build(Object... items) {
		SinglyLinkedList list = new SinglyLinkedList();
		for (Object item : items) {
			list.add(item);
		}
		return list;
	}

	@Test
	void splitList() {
		// explicit examples: the original keeps the first (n + 1) / 2 elements
		SinglyLinkedList empty = build();
		assertEquals("[]", empty.splitList().toString());
		assertEquals("[]", empty.toString());

		SinglyLinkedList one = build(1);
		assertEquals("[]", one.splitList().toString());
		assertEquals("[1]", one.toString());

		SinglyLinkedList two = build(1, 2);
		assertEquals("[2]", two.splitList().toString());
		assertEquals("[1]", two.toString());

		SinglyLinkedList three = build(1, 2, 3);
		assertEquals("[3]", three.splitList().toString());
		assertEquals("[1, 2]", three.toString());

		SinglyLinkedList four = build(1, 2, 3, 4);
		assertEquals("[3, 4]", four.splitList().toString());
		assertEquals("[1, 2]", four.toString());

		SinglyLinkedList five = build(1, 2, 3, 4, 5);
		assertEquals("[4, 5]", five.splitList().toString());
		assertEquals("[1, 2, 3]", five.toString());

		// every size up to 20 splits into (n + 1) / 2 and n / 2 with nothing lost
		for (int n = 0; n <= 20; n++) {
			Object[] items = new Object[n];
			StringBuilder firstExpected = new StringBuilder("[");
			StringBuilder secondExpected = new StringBuilder("[");
			for (int i = 0; i < n; i++) {
				items[i] = i;
				StringBuilder target = (i < (n + 1) / 2) ? firstExpected : secondExpected;
				if (target.length() > 1) {
					target.append(", ");
				}
				target.append(i);
			}
			SinglyLinkedList list = build(items);
			SinglyLinkedList second = list.splitList();
			assertEquals(firstExpected.append("]").toString(), list.toString(), "first half, n = " + n);
			assertEquals(secondExpected.append("]").toString(), second.toString(), "second half, n = " + n);
		}

		// the two halves are independent lists afterwards
		SinglyLinkedList list = build("a", "b", "c", "d");
		SinglyLinkedList second = list.splitList();
		list.add("x");
		second.add("y");
		assertEquals("[a, b, x]", list.toString());
		assertEquals("[c, d, y]", second.toString());
	}

	@Test
	void swapElts() {
		// ordinary swaps, in either argument order
		SinglyLinkedList list = build("a", "b", "c", "d", "e");
		list.swapElts(1, 3);
		assertEquals("[a, d, c, b, e]", list.toString());

		list = build("a", "b", "c", "d", "e");
		list.swapElts(3, 1);
		assertEquals("[a, d, c, b, e]", list.toString());

		// first and last element
		list = build("a", "b", "c", "d", "e");
		list.swapElts(0, 4);
		assertEquals("[e, b, c, d, a]", list.toString());

		// adjacent elements
		list = build("a", "b", "c");
		list.swapElts(0, 1);
		assertEquals("[b, a, c]", list.toString());

		// two-element list
		list = build("a", "b");
		list.swapElts(0, 1);
		assertEquals("[b, a]", list.toString());

		// same index: no change
		list = build("a", "b", "c");
		list.swapElts(1, 1);
		assertEquals("[a, b, c]", list.toString());

		// either index out of bounds: the list is not modified
		list = build("a", "b", "c");
		list.swapElts(1, 3);
		assertEquals("[a, b, c]", list.toString());
		list.swapElts(3, 1);
		assertEquals("[a, b, c]", list.toString());
		list.swapElts(-1, 2);
		assertEquals("[a, b, c]", list.toString());
		list.swapElts(0, -1);
		assertEquals("[a, b, c]", list.toString());
		list.swapElts(5, 6);
		assertEquals("[a, b, c]", list.toString());

		// empty list and single-element list
		list = build();
		list.swapElts(0, 1);
		assertEquals("[]", list.toString());
		list = build("a");
		list.swapElts(0, 0);
		assertEquals("[a]", list.toString());
	}

	@Test
	void subSet() {
		SinglyLinkedList list = build(10, 20, 30, 40, 50);

		// middle section, inclusive on both ends
		assertEquals(Set.of(20, 30, 40), list.subSet(1, 3));
		assertEquals(Set.of(30), list.subSet(2, 2));

		// the whole list
		assertEquals(Set.of(10, 20, 30, 40, 50), list.subSet(0, 4));

		// a before the start is treated like 0, b after the end like the last index
		assertEquals(Set.of(10, 20, 30), list.subSet(-5, 2));
		assertEquals(Set.of(40, 50), list.subSet(3, 100));
		assertEquals(Set.of(10, 20, 30, 40, 50), list.subSet(-5, 100));

		// a > b: empty
		assertTrue(list.subSet(3, 1).isEmpty());

		// range entirely outside the list: empty
		assertTrue(list.subSet(-5, -1).isEmpty());
		assertTrue(list.subSet(10, 20).isEmpty());

		// empty list
		assertTrue(build().subSet(0, 5).isEmpty());

		// duplicates in the list show up only once in the set
		SinglyLinkedList dups = build(1, 2, 2, 3, 1);
		Set<Object> result = dups.subSet(0, 4);
		assertEquals(3, result.size());
		assertEquals(Set.of(1, 2, 3), result);

		// the list itself is not changed
		assertEquals("[10, 20, 30, 40, 50]", list.toString());
	}
}

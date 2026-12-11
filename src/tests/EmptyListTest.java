package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

import Slns.EmptyList;
import Slns.NonEmptyList;
import Slns.PolymorphicList;

class EmptyListTest {

	@Test
	void insert() {
		EmptyList empty = new EmptyList();
		NonEmptyList result = empty.insert(5);
		assertEquals("[5]", result.toString());

		// inserting again goes at the front
		assertEquals("[3, 5]", result.insert(3).toString());

		// the empty list itself is unchanged
		assertEquals("[]", empty.toString());
	}

	@Test
	void sum() {
		assertEquals(0, new EmptyList().sum());
	}

	@Test
	void getFirstXElts() {
		EmptyList empty = new EmptyList();
		for (int num : new int[] { 0, 1, 3, 100, -1 }) {
			PolymorphicList result = empty.getFirstXElts(num);
			assertInstanceOf(EmptyList.class, result);
			assertEquals("[]", result.toString());
		}
	}

	@Test
	void maxIndex() {
		assertEquals(-1, new EmptyList().maxIndex());
	}
}

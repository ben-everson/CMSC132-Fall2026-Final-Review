package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import Slns.EmptyList;
import Slns.NonEmptyList;
import Slns.PolymorphicList;

class NonEmptyListTest {

	// Builds a list holding the values in the order given, e.g. list(1, 2, 3)
	// prints as [1, 2, 3]. (insert adds at the front, so insert in reverse.)
	private static NonEmptyList list(int... values) {
		PolymorphicList result = new EmptyList();
		for (int i = values.length - 1; i >= 0; i--) {
			result = result.insert(values[i]);
		}
		return (NonEmptyList) result;
	}

	@Test
	void insert() {
		NonEmptyList original = list(2, 3);
		NonEmptyList result = original.insert(1);

		// goes at the front
		assertEquals("[1, 2, 3]", result.toString());
		assertEquals("[0, 1, 2, 3]", result.insert(0).toString());

		// the original list is unchanged
		assertEquals("[2, 3]", original.toString());

		// duplicates and negatives are fine
		assertEquals("[-1, 2, 3]", original.insert(-1).toString());
		assertEquals("[2, 2, 3]", original.insert(2).toString());
	}

	@Test
	void sum() {
		assertEquals(4, list(4).sum());
		assertEquals(10, list(1, 2, 3, 4).sum());
		assertEquals(-4, list(-5, 3, -2).sum());
		assertEquals(0, list(0).sum());
		assertEquals(0, list(5, -5).sum());
	}

	@Test
	void getFirstXElts() {
		NonEmptyList original = list(1, 2, 3, 4, 5);

		assertEquals("[1]", original.getFirstXElts(1).toString());
		assertEquals("[1, 2, 3]", original.getFirstXElts(3).toString());
		assertEquals("[1, 2, 3, 4]", original.getFirstXElts(4).toString());

		// exactly the length, and more than the length: whole list
		assertEquals("[1, 2, 3, 4, 5]", original.getFirstXElts(5).toString());
		assertEquals("[1, 2, 3, 4, 5]", original.getFirstXElts(10).toString());

		// zero or negative: nothing
		assertEquals("[]", original.getFirstXElts(0).toString());
		assertEquals("[]", original.getFirstXElts(-2).toString());

		// single element list
		assertEquals("[9]", list(9).getFirstXElts(3).toString());
		assertEquals("[9]", list(9).getFirstXElts(1).toString());
		assertEquals("[]", list(9).getFirstXElts(0).toString());

		// the original list is unchanged
		assertEquals("[1, 2, 3, 4, 5]", original.toString());
	}

	@Test
	void maxIndex() {
		// single element
		assertEquals(0, list(7).maxIndex());
		assertEquals(0, list(-1).maxIndex());

		// maximum at the front, in the middle, and at the end
		assertEquals(0, list(9, 1, 2).maxIndex());
		assertEquals(1, list(1, 5, 3).maxIndex());
		assertEquals(2, list(1, 2, 9).maxIndex());
		assertEquals(5, list(1, 2, 3, 4, 5, 6).maxIndex());

		// ties give the first occurrence
		assertEquals(1, list(3, 8, 8, 1).maxIndex());
		assertEquals(0, list(4, 4, 4).maxIndex());

		// all negative (a default of 0 would be wrong)
		assertEquals(1, list(-5, -2, -9).maxIndex());
	}
}

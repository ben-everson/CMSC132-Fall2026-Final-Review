package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import trees.BinarySearchTree;

class BinarySearchTreeTest {

	// Inserts the values in the given order
	private static BinarySearchTree build(int... values) {
		BinarySearchTree tree = new BinarySearchTree();
		for (int v : values) {
			tree.insert(v);
		}
		return tree;
	}

	// Shape:        50
	//             /    \
	//           30      70
	//          /  \    /  \
	//        20   40  60   80
	private static BinarySearchTree perfectTree() {
		return build(50, 30, 70, 20, 40, 60, 80);
	}

	@Test
	void isFull() {
		// empty tree and single node count as full
		assertTrue(build().isFull());
		assertTrue(build(5).isFull());

		// root with exactly one child is not full (either side)
		assertFalse(build(5, 3).isFull());
		assertFalse(build(5, 8).isFull());

		// root with two children is full
		assertTrue(build(5, 3, 8).isFull());

		// full with two levels of children
		assertTrue(build(5, 3, 8, 1, 4).isFull());
		assertTrue(perfectTree().isFull());

		// the problem is deeper in the tree, not at the root
		assertFalse(build(5, 3, 8, 1).isFull());      // 3 has only a left child
		assertFalse(build(5, 3, 8, 4).isFull());      // 3 has only a right child
		assertFalse(build(5, 3, 8, 1, 4, 9).isFull()); // 8 has only a right child

		// a chain (every node has one child) is not full
		assertFalse(build(1, 2, 3, 4).isFull());

		// full but not perfect: leaves at different depths
		assertTrue(build(10, 5, 15, 12, 20, 11, 13).isFull());
	}

	@Test
	void numInRange() {
		BinarySearchTree tree = perfectTree();

		// the whole tree, and ranges that extend past it on either side
		assertEquals(7, tree.numInRange(20, 80));
		assertEquals(7, tree.numInRange(0, 100));
		assertEquals(7, tree.numInRange(Integer.MIN_VALUE, Integer.MAX_VALUE));

		// bounds are inclusive
		assertEquals(5, tree.numInRange(30, 70));
		assertEquals(1, tree.numInRange(40, 40));
		assertEquals(2, tree.numInRange(20, 30));

		// strictly inside bounds
		assertEquals(3, tree.numInRange(31, 69)); // 40, 50, 60
		assertEquals(1, tree.numInRange(21, 39)); // 30

		// one-sided overlaps
		assertEquals(3, tree.numInRange(55, 100)); // 60, 70, 80
		assertEquals(1, tree.numInRange(-5, 20));  // 20
		assertEquals(2, tree.numInRange(0, 35));   // 20, 30

		// no matches
		assertEquals(0, tree.numInRange(41, 49));  // falls between two values
		assertEquals(0, tree.numInRange(45, 45));  // single value not present
		assertEquals(0, tree.numInRange(0, 10));   // entirely below
		assertEquals(0, tree.numInRange(90, 100)); // entirely above
		assertEquals(0, tree.numInRange(70, 30));  // a > b
		assertEquals(0, build().numInRange(0, 100)); // empty tree
	}

	@Test
	void search() {
		BinarySearchTree tree = perfectTree();

		// every value present is found (root, internal nodes, leaves)
		for (int v : new int[] { 50, 30, 70, 20, 40, 60, 80 }) {
			assertTrue(tree.search(v), "should find " + v);
		}

		// values that are absent: below, above, and in the gaps
		for (int v : new int[] { 0, 10, 25, 45, 55, 65, 75, 100 }) {
			assertFalse(tree.search(v), "should not find " + v);
		}

		// empty tree
		assertFalse(build().search(1));

		// negative values and a lopsided tree
		BinarySearchTree lopsided = build(1, 2, 3, -4, -5);
		assertTrue(lopsided.search(-5));
		assertTrue(lopsided.search(3));
		assertFalse(lopsided.search(0));
		assertFalse(lopsided.search(-6));
	}
}

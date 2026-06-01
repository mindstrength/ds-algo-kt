package com.github.mindstrength.dsalgokt

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

@DisplayName("BinarySearchTree Tests")
class BinarySearchTreeTest {

    private lateinit var tree: BinarySearchTree<Int>

    @BeforeEach
    fun setUp() {
        tree = BinarySearchTree.naturalOrder()
    }

    // ==================== isEmpty() Tests ====================
    
    @Test
    @DisplayName("isEmpty() returns true for new tree")
    fun testIsEmptyOnNewTree() {
        assertTrue(tree.isEmpty())
    }

    @Test
    @DisplayName("isEmpty() returns false after adding element")
    fun testIsEmptyAfterAdd() {
        tree.add(5)
        assertFalse(tree.isEmpty())
    }

    @Test
    @DisplayName("isEmpty() returns true after clear()")
    fun testIsEmptyAfterClear() {
        tree.add(5)
        tree.clear()
        assertTrue(tree.isEmpty())
    }

    // ==================== size Tests ====================

    @Test
    @DisplayName("size is 0 for new tree")
    fun testSizeOnNewTree() {
        assertEquals(0, tree.size)
    }

    @Test
    @DisplayName("size increases after add()")
    fun testSizeAfterSingleAdd() {
        tree.add(5)
        assertEquals(1, tree.size)
    }

    @Test
    @DisplayName("size increases correctly with multiple adds")
    fun testSizeWithMultipleAdds() {
        tree.add(5)
        tree.add(3)
        tree.add(7)
        tree.add(1)
        tree.add(9)
        assertEquals(5, tree.size)
    }

    @Test
    @DisplayName("size remains same when adding duplicate")
    fun testSizeWithDuplicate() {
        tree.add(5)
        assertEquals(1, tree.size)
        tree.add(5)
        assertEquals(1, tree.size)
    }

    @Test
    @DisplayName("size becomes 0 after clear()")
    fun testSizeAfterClear() {
        tree.add(5)
        tree.add(3)
        tree.add(7)
        assertEquals(3, tree.size)
        tree.clear()
        assertEquals(0, tree.size)
    }

    // ==================== add() Tests ====================

    @Test
    @DisplayName("add() returns true for new element")
    fun testAddNewElement() {
        assertTrue(tree.add(5))
    }

    @Test
    @DisplayName("add() returns false for duplicate element")
    fun testAddDuplicateElement() {
        tree.add(5)
        assertFalse(tree.add(5))
    }

    @Test
    @DisplayName("add() with single element")
    fun testAddSingleElement() {
        tree.add(5)
        assertEquals(1, tree.size)
        assertTrue(tree.contains(5))
    }

    @Test
    @DisplayName("add() multiple elements in ascending order")
    fun testAddMultipleAscending() {
        repeat(5) {
            tree.add(it)
        }
        assertEquals(5, tree.size)
        repeat(5) {
            assertTrue(tree.contains(it))
        }
    }

    @Test
    @DisplayName("add() multiple elements in descending order")
    fun testAddMultipleDescending() {
        repeat(5) {
            tree.add(-1 - it)
        }
        assertEquals(5, tree.size)
        repeat(5) {
            assertTrue(tree.contains(-1 - it))
        }
    }

    @Test
    @DisplayName("add() multiple elements in random order")
    fun testAddMultipleRandom() {
        val elements = listOf(50, 30, 70, 20, 40, 60, 80)
        for (element in elements) {
            tree.add(element)
        }
        assertEquals(elements.size, tree.size)
        for (element in elements) {
            assertTrue(tree.contains(element))
        }
    }

    @Test
    @DisplayName("add() builds valid binary search tree structure")
    fun testAddStructure() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(20)
        tree.add(40)
        tree.add(60)
        tree.add(80)
        
        assertEquals(7, tree.size)
        
        // Verify all elements are present
        for (value in listOf(50, 30, 70, 20, 40, 60, 80)) {
            assertTrue(tree.contains(value))
        }
    }

    // ==================== contains() Tests ====================

    @Test
    @DisplayName("contains() returns false for empty tree")
    fun testContainsOnEmptyTree() {
        assertFalse(tree.contains(5))
    }

    @Test
    @DisplayName("contains() returns true for added element")
    fun testContainsForAddedElement() {
        tree.add(5)
        assertTrue(tree.contains(5))
    }

    @Test
    @DisplayName("contains() returns false for non-added element")
    fun testContainsForNonAddedElement() {
        tree.add(5)
        assertFalse(tree.contains(10))
    }

    @Test
    @DisplayName("contains() works for root element")
    fun testContainsRoot() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        assertTrue(tree.contains(50))
    }

    @Test
    @DisplayName("contains() works for left child")
    fun testContainsLeftChild() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        assertTrue(tree.contains(30))
    }

    @Test
    @DisplayName("contains() works for right child")
    fun testContainsRightChild() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        assertTrue(tree.contains(70))
    }

    @Test
    @DisplayName("contains() works for deeply nested elements")
    fun testContainsDeepNestedElement() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(20)
        tree.add(40)
        tree.add(60)
        tree.add(80)
        tree.add(10)
        tree.add(25)
        
        assertTrue(tree.contains(10))
        assertTrue(tree.contains(25))
    }

    @Test
    @DisplayName("contains() returns false for values between existing elements")
    fun testContainsValuesBetween() {
        tree.add(10)
        tree.add(20)
        tree.add(30)
        
        assertFalse(tree.contains(15))
        assertFalse(tree.contains(25))
    }

    // ==================== clear() Tests ====================

    @Test
    @DisplayName("clear() empties the tree")
    fun testClearEmptiesTree() {
        tree.add(5)
        tree.add(3)
        tree.add(7)
        tree.clear()
        
        assertEquals(0, tree.size)
        assertTrue(tree.isEmpty())
    }

    @Test
    @DisplayName("clear() on empty tree does nothing")
    fun testClearOnEmptyTree() {
        tree.clear()
        assertEquals(0, tree.size)
        assertTrue(tree.isEmpty())
    }

    @Test
    @DisplayName("tree can be reused after clear()")
    fun testReuseAfterClear() {
        tree.add(5)
        tree.add(3)
        tree.clear()
        
        assertTrue(tree.add(10))
        assertTrue(tree.add(5))
        assertEquals(2, tree.size)
        assertTrue(tree.contains(10))
        assertTrue(tree.contains(5))
    }

    // ==================== Factory Method Tests ====================

    @Test
    @DisplayName("naturalOrder() creates tree for Comparable types")
    fun testNaturalOrderFactory() {
        val tree = BinarySearchTree.naturalOrder<Int>()
        assertTrue(tree.add(5))
        assertTrue(tree.contains(5))
    }

    @Test
    @DisplayName("withComparator() creates tree with custom comparator")
    fun testWithComparatorFactory() {
        val tree = BinarySearchTree.withComparator(
            Comparator { a: Int, b: Int -> b.compareTo(a) } // Reverse order
        )
        tree.add(50)
        tree.add(30)
        tree.add(70)
        
        assertEquals(3, tree.size)
        assertTrue(tree.contains(50))
        assertTrue(tree.contains(30))
        assertTrue(tree.contains(70))
    }

    @Test
    @DisplayName("withComparator() works with custom objects")
    fun testWithComparatorCustomObjects() {
        data class Person(val name: String, val age: Int)
        
        val tree = BinarySearchTree.withComparator(
            Comparator { p1: Person, p2: Person -> p1.age.compareTo(p2.age) }
        )
        
        val alice = Person("Alice", 30)
        val bob = Person("Bob", 25)
        val charlie = Person("Charlie", 35)
        
        tree.add(alice)
        tree.add(bob)
        tree.add(charlie)
        
        assertEquals(3, tree.size)
        assertTrue(tree.contains(alice))
    }

    // ==================== String/Comparable Type Tests ====================

    @Test
    @DisplayName("works with String type")
    fun testWithStringType() {
        val stringTree = BinarySearchTree.naturalOrder<String>()
        
        stringTree.add("dog")
        stringTree.add("apple")
        stringTree.add("zebra")
        stringTree.add("monkey")
        
        assertEquals(4, stringTree.size)
        assertTrue(stringTree.contains("dog"))
        assertTrue(stringTree.contains("apple"))
        assertTrue(stringTree.contains("zebra"))
        assertTrue(stringTree.contains("monkey"))
        assertFalse(stringTree.contains("cat"))
    }

    // ==================== Edge Cases ====================

    @Test
    @DisplayName("handles negative numbers")
    fun testNegativeNumbers() {
        tree.add(0)
        tree.add(-5)
        tree.add(5)
        tree.add(-10)
        tree.add(10)
        
        assertEquals(5, tree.size)
        assertTrue(tree.contains(-10))
        assertTrue(tree.contains(-5))
        assertTrue(tree.contains(0))
        assertTrue(tree.contains(5))
        assertTrue(tree.contains(10))
    }

    @Test
    @DisplayName("handles large numbers")
    fun testLargeNumbers() {
        tree.add(Int.MAX_VALUE)
        tree.add(Int.MIN_VALUE)
        tree.add(0)
        
        assertEquals(3, tree.size)
        assertTrue(tree.contains(Int.MAX_VALUE))
        assertTrue(tree.contains(Int.MIN_VALUE))
        assertTrue(tree.contains(0))
    }

    @Test
    @DisplayName("maintains correctness with many duplicates")
    fun testManyDuplicateAttempts() {
        tree.add(5)
        assertEquals(1, tree.size)

        repeat(10) {
            assertFalse(tree.add(5))
        }
        
        assertEquals(1, tree.size)
        assertTrue(tree.contains(5))
    }

    @Test
    @DisplayName("handles rapid add/contains operations")
    fun testRapidOperations() {
        val values = (1..100).toList()
        
        for (value in values) {
            assertTrue(tree.add(value))
        }
        
        for (value in values) {
            assertTrue(tree.contains(value))
        }
        
        assertEquals(100, tree.size)
    }

    // ==================== remove() Tests ====================

    @Test
    @DisplayName("remove() removes a leaf node")
    fun testRemoveLeaf() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(20) // leaf
        assertTrue(tree.contains(20))
        assertTrue(tree.remove(20))
        assertFalse(tree.contains(20))
        assertEquals(3, tree.size)
    }

    @Test
    @DisplayName("remove() removes a node with one child")
    fun testRemoveNodeWithOneChild() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(20)
        tree.add(25) // 20 has one right child (25)

        assertTrue(tree.contains(20))
        assertTrue(tree.contains(25))
        assertTrue(tree.remove(20))
        assertFalse(tree.contains(20))
        assertTrue(tree.contains(25))
        assertEquals(4, tree.size)
    }

    @Test
    @DisplayName("remove() removes a node with two children")
    fun testRemoveNodeWithTwoChildren() {
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(20)
        tree.add(40)
        tree.add(35)
        tree.add(45)

        assertTrue(tree.contains(30))
        assertTrue(tree.remove(30))
        assertFalse(tree.contains(30))
        // Other nodes should remain
        assertTrue(tree.contains(20))
        assertTrue(tree.contains(40))
        assertEquals(6, tree.size)
    }

    @Test
    @DisplayName("remove() removes the root node")
    fun testRemoveRoot() {
        tree.add(50)
        tree.add(30)
        tree.add(70)

        assertTrue(tree.contains(50))
        assertTrue(tree.remove(50))
        assertFalse(tree.contains(50))
        assertEquals(2, tree.size)
        assertTrue(tree.contains(30))
        assertTrue(tree.contains(70))
    }

    @Test
    @DisplayName("remove() returns false for non-existent element")
    fun testRemoveNonExistent() {
        tree.add(50)
        tree.add(30)
        tree.add(70)

        assertFalse(tree.remove(100))
        assertEquals(3, tree.size)
    }

    @Test
    @DisplayName("remove() on single-node tree removes root")
    fun testRemoveOnlyRoot() {
        val single = BinarySearchTree.naturalOrder<Int>()
        assertTrue(single.add(10))
        assertEquals(1, single.size)

        assertTrue(single.remove(10))
        assertEquals(0, single.size)
        assertFalse(single.contains(10))
    }

    @Test
    @DisplayName("remove() replaces parent's right child when it has one child")
    fun testRemoveParentRightChildOneChild() {
        // Structure:
        //    50
        //   /  
        // 30   70
        //  \
        //   40
        //     \
        //     45
        tree.add(50)
        tree.add(30)
        tree.add(70)
        tree.add(40)
        tree.add(45)

        // Remove 40 (which is right child of 30 and has one right child 45)
        assertTrue(tree.contains(40))
        assertTrue(tree.contains(45))
        assertTrue(tree.remove(40))
        assertFalse(tree.contains(40))
        assertTrue(tree.contains(45))
        assertEquals(4, tree.size)
    }

    @Test
    @DisplayName("remove() on empty tree returns false")
    fun testRemoveOnEmptyTree() {
        val empty = BinarySearchTree.naturalOrder<Int>()
        assertFalse(empty.remove(1))
        assertEquals(0, empty.size)
    }
}

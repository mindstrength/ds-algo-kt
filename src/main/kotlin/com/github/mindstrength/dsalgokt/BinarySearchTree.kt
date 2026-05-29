package com.github.mindstrength.dsalgokt

class BinarySearchTree<T> private constructor(
    private val comparator: Comparator<in T>
) {

    companion object {
        /**
         * Factory for Comparable types.
         */
        fun <T: Comparable<T>> naturalOrder(): BinarySearchTree<T> {
            return BinarySearchTree(Comparator.naturalOrder())
        }

        /**
         * Factory for arbitrary types using a Comparator.
         */
        fun <T> withComparator(
            comparator: Comparator<in T>
        ): BinarySearchTree<T> {
            return BinarySearchTree(comparator)
        }
    }

    private data class Node<T>(
        var value: T,
        var left: Node<T>? = null,
        var right: Node<T>? = null
    )

    private var _root: Node<T>? = null
    private var _count: Int = 0

    val size: Int
        get() = _count

    fun isEmpty(): Boolean {
        return _count == 0
    }

    fun contains(element: T): Boolean {
        var cur = _root
        while (cur != null) {
            val comparison = comparator.compare(element, cur.value)
            cur = when {
                comparison < 0 -> cur.left
                comparison > 0 -> cur.right
                else -> return true
            }
        }
        return false
    }

    fun add(element: T): Boolean {
        if (_root == null) {
            _root = Node(element)
            _count = 1
            return true
        }

        val queue = ArrayDeque<Node<T>>()
        queue.addLast(_root!!)

        while (queue.isNotEmpty()) {
            val cur = queue.removeFirst()
            val comparison = comparator.compare(element, cur.value)

            when {
                comparison < 0 -> {
                    if (cur.left == null) {
                        cur.left = Node(element)
                        ++_count
                        return true
                    } else {
                        queue.addLast(cur.left!!)
                    }
                }
                comparison > 0 -> {
                    if (cur.right == null) {
                        cur.right = Node(element)
                        ++_count
                        return true
                    } else {
                        queue.addLast(cur.right!!)
                    }
                }
                else -> return false // Skip duplicates.
            }
        }
        return false
    }

    fun remove(element: T): Boolean {
        TODO("Not yet implemented")

        /*
        var parent: Node<T>? = null
        var cur = _root

        // Find the node to remove.
        while (cur != null) {
            val comparison = comparator.compare(element, cur.value)

            when {
                comparison < 0 -> {
                    parent = cur
                    cur = cur.left
                }
                comparison > 0 -> {
                    parent = cur
                    cur = cur.right
                }
                else -> break
            }
        }

        // Element not found.
        if (cur == null) {
            return false
        }

        // Case 1 & 2:
        // Node has 0 or 1 child.
        if (cur.left == null || cur.right == null) {
            val replacement = cur.left ?: cur.right

            when {
                parent == null -> {
                    // Removing root.
                    _root = replacement
                }
                parent.left === cur -> {
                    parent.left = replacement
                }
                else -> {
                    parent.right = replacement
                }
            }
        } else {
            // Case 3:
            // Node has 2 children.
            // Find inorder successor (smallest in right subtree).
            var successorParent = cur
            var successor = cur.right!!

            while (successor.left != null) {
                successorParent = successor
                successor = successor.left!!
            }

            // Copy successor value into current node.
            cur.value = successor.value

            // Remove successor node.
            val successorChild = successor.right

            if (successorParent.left === successor) {
                successorParent.left = successorChild
            } else {
                successorParent.right = successorChild
            }
        }

        --_count
        return true
         */
    }

    fun clear() {
        _root = null
        _count = 0
    }
}
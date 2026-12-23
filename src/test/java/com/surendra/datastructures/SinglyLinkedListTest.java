package com.surendra.datastructures;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {
    @Test
    void addsAtBothEndsAndRemovesFromTheFront() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        list.addLast(2);
        list.addFirst(1);
        list.addLast(3);

        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(1, list.removeFirst());
        assertEquals(2, list.get(0));
    }

    @Test
    void becomesEmptyAfterRemovingItsOnlyItemAndCanBeReused() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("first");

        assertEquals("first", list.removeFirst());
        assertTrue(list.isEmpty());

        list.addLast("second");
        assertEquals("second", list.get(0));
        assertFalse(list.isEmpty());
    }

    @Test
    void rejectsRemovalFromAnEmptyListAndInvalidIndexes() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        assertThrows(NoSuchElementException.class, list::removeFirst);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        list.addFirst(10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }
}

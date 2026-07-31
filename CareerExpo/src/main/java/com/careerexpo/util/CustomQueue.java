package com.careerexpo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A hand-rolled generic FIFO queue backed by a singly linked list.
 *
 * This exists (rather than just using java.util.LinkedList) to demonstrate
 * the "Basic DSA" requirement explicitly: enqueue/dequeue are O(1), and the
 * structure models the physical token line at the registration desk.
 *
 * @param <T> the type of element held in the queue
 */
public class CustomQueue<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head; // front of the line (next to be served)
    private Node<T> tail; // back of the line (most recently joined)
    private int size;

    public void enqueue(T item) {
        Node<T> node = new Node<>(item);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public T dequeue() {
        if (head == null) {
            throw new NoSuchElementException("Queue is empty - no candidates waiting.");
        }
        T value = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    public T peek() {
        if (head == null) {
            throw new NoSuchElementException("Queue is empty - no candidates waiting.");
        }
        return head.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}

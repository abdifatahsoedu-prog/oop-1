package com.linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class CircularDoublyLinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private int size;

    public CircularDoublyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = newNode;
            head.setNext(head);
            head.setPrevious(head);
        } else {
            Node<T> tail = head.getPrevious();
            newNode.setNext(head);
            newNode.setPrevious(tail);
            head.setPrevious(newNode);
            tail.setNext(newNode);
            head = newNode;
        }
        size++;
    }

    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = newNode;
            head.setNext(head);
            head.setPrevious(head);
        } else {
            Node<T> tail = head.getPrevious();
            newNode.setNext(head);
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            head.setPrevious(newNode);
        }
        size++;
    }

    public void addAfter(int index, T data) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
        Node<T> current = getNodeAt(index);
        Node<T> newNode = new Node<>(data);
        newNode.setNext(current.getNext());
        newNode.setPrevious(current);
        current.getNext().setPrevious(newNode);
        current.setNext(newNode);
        size++;
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }
        T data = head.getData();
        if (size == 1) {
            head = null;
        } else {
            Node<T> tail = head.getPrevious();
            Node<T> newHead = head.getNext();
            tail.setNext(newHead);
            newHead.setPrevious(tail);
            head = newHead;
        }
        size--;
        return data;
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }
        Node<T> tail = head.getPrevious();
        T data = tail.getData();
        if (size == 1) {
            head = null;
        } else {
            Node<T> newTail = tail.getPrevious();
            newTail.setNext(head);
            head.setPrevious(newTail);
        }
        size--;
        return data;
    }

    public T removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
        if (index == 0) {
            return removeFirst();
        }
        Node<T> current = getNodeAt(index);
        T data = current.getData();
        current.getPrevious().setNext(current.getNext());
        current.getNext().setPrevious(current.getPrevious());
        size--;
        return data;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
        return getNodeAt(index).getData();
    }

    private Node<T> getNodeAt(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public boolean contains(T data) {
        if (isEmpty()) {
            return false;
        }
        Node<T> current = head;
        do {
            if (current.getData() != null && current.getData().equals(data)) {
                return true;
            }
            if (current.getData() == null && data == null) {
                return true;
            }
            current = current.getNext();
        } while (current != head);
        return false;
    }

    public int indexOf(T data) {
        if (isEmpty()) {
            return -1;
        }
        Node<T> current = head;
        int index = 0;
        do {
            if (current.getData() != null && current.getData().equals(data)) {
                return index;
            }
            if (current.getData() == null && data == null) {
                return index;
            }
            current = current.getNext();
            index++;
        } while (current != head);
        return -1;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        int count = 0;
        do {
            sb.append(current.getData());
            if (count < size - 1) {
                sb.append(" <-> ");
            }
            current = current.getNext();
            count++;
        } while (current != head && count < size);
        sb.append("]");
        return sb.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new CircularListIterator();
    }

    private class CircularListIterator implements Iterator<T> {
        private Node<T> current;
        private int visited;

        public CircularListIterator() {
            this.current = head;
            this.visited = 0;
        }

        @Override
        public boolean hasNext() {
            return visited < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = current.getData();
            current = current.getNext();
            visited++;
            return data;
        }
    }
}


package com.demo;

import com.linkedlist.DoublyLinkedList;
import com.linkedlist.CircularDoublyLinkedList;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Doubly Linked Lists Demo ===\n");
        
        System.out.println("--- DoublyLinkedList ---\n");
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        
        System.out.println("Empty list: " + list);
        System.out.println("Size: " + list.size());
        System.out.println();
        
        System.out.println("addFirst(3, 2, 1):");
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        System.out.println(list);
        System.out.println();
        
        System.out.println("addLast(4, 5):");
        list.addLast(4);
        list.addLast(5);
        System.out.println(list);
        System.out.println();
        
        System.out.println("Get by index:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("[" + i + "] = " + list.get(i));
        }
        System.out.println();
        
        System.out.println("addAfter(2, 99):");
        list.addAfter(2, 99);
        System.out.println(list);
        System.out.println();
        
        System.out.println("contains(99): " + list.contains(99));
        System.out.println("indexOf(99): " + list.indexOf(99));
        System.out.println();
        
        System.out.print("Iterator: ");
        for (Integer element : list) {
            System.out.print(element + " ");
        }
        System.out.println("\n");
        
        System.out.println("removeAt(3): " + list.removeAt(3));
        System.out.println(list);
        System.out.println("removeFirst(): " + list.removeFirst());
        System.out.println(list);
        System.out.println("removeLast(): " + list.removeLast());
        System.out.println(list);
        System.out.println();
        
        System.out.println("--- CircularDoublyLinkedList ---\n");
        CircularDoublyLinkedList<Integer> circularList = new CircularDoublyLinkedList<>();
        
        System.out.println("addFirst(10), addLast(20, 30, 40):");
        circularList.addFirst(10);
        circularList.addLast(20);
        circularList.addLast(30);
        circularList.addLast(40);
        System.out.println(circularList);
        System.out.println();
        
        System.out.println("Get by index:");
        for (int i = 0; i < circularList.size(); i++) {
            System.out.println("[" + i + "] = " + circularList.get(i));
        }
        System.out.println();
        
        System.out.print("Iterator: ");
        for (Integer element : circularList) {
            System.out.print(element + " ");
        }
        System.out.println("\n");
        
        System.out.println("removeFirst(): " + circularList.removeFirst());
        System.out.println(circularList);
        System.out.println("removeLast(): " + circularList.removeLast());
        System.out.println(circularList);
        System.out.println();
        
        System.out.println("=== Demo Complete ===");
    }
}


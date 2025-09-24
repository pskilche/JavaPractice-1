package com.kilches.dsandalgos;

public class LinkedList {

    Node head;
    class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void pushData(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
            newNode.next = null;
        }
    }

    public void printMe(Node first) {
        Node temp = first;
        while(temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    private Node removeNthElementFromEnd(LinkedList list, int n) {
        int length = 0;
        Node temp = head;
        while(temp != null) {
            length++;
            temp = temp.next;
        }

        int indexOfTheElementToBeDeleted = length - n;
        temp = head;
        for(int i=0;i<indexOfTheElementToBeDeleted-1;i++){
                temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.pushData(1);
        linkedList.pushData(5);
        linkedList.pushData(3);
        linkedList.pushData(4);
        linkedList.pushData(9);

        linkedList.printMe(linkedList.head);

        //delete nth element from the list
        int n = 2;
        linkedList.removeNthElementFromEnd(linkedList, n);
        System.out.println("");
        linkedList.printMe(linkedList.head);
    }
}

package org.example.part3.part3_1;

import org.w3c.dom.Node;

public class MyCustomLinkedList<T> {
    MyNode<T> head;
    MyNode<T> tail;
    long size;

    public void add(T data) {
        MyNode newNode = new MyNode(data);
        if (head == null) {
            head = tail = newNode;
        }else{

        }
    }
}

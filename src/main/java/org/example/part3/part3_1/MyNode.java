package org.example.part3.part3_1;

public class MyNode<T> {
    T data;
    MyNode next;
    MyNode prev;

    public MyNode(MyNode<T> prev, T data, MyNode<T> next) {
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    public MyNode(T data) {
        this.data = data;
    }
}

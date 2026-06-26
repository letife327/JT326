package org.example.part1.task3;

public class Test {
    public static void main(String[] args) {
        Address address = new Address("Baku,Yasamal");
        Person p1 = new Person(1,"Ali",address); //111
        Person p2 = new Person(
                p1.getId(),
                p1.getName(),
                p1.getAddress()
        );


        p2.getAddress().setDescription("Ganca");

        System.out.println(p1);
        System.out.println(p2);

    }
}

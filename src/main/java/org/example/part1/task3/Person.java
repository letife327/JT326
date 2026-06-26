package org.example.part1.task3;

import java.util.Objects;

public class Person {
    private int id;
    private String name;
    private Address address; //has a

    public Person(){}
    public Person(int id,String name,Address address){
        this.id = id;
        this.name=name;
        this.address=new Address(address.getDescription());
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id && Objects.equals(name, person.name) && Objects.equals(address, person.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, address);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address; //new Address(this.address.getDescription());
    }

    public void setAddress(Address address) {
        this.address = address;//new Address(address.getDescription());
    }
}

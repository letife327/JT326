package org.example.part1.task3;

import java.util.Objects;

public class Address {
    private String description;

    public String getDescription() {
        return description;
    }
    public Address(){
    }

    public Address(String description){
        this.description = description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(description, address.description);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(description);
    }

    @Override
    public String toString() {
        return "Address{" +
                "description='" + description + '\'' +
                '}';
    }
}


package com.shopsphere.core.model;

import com.shopsphere.common.Identifiable;
import java.util.Objects;

public class Customer implements Identifiable<Long> {

    private Long id;
    private String name;
    private String email;

    // Constructor
    public Customer(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters
    @Override
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // ToString
    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}


package com.shopsphere.core.model;

import com.shopsphere.common.Identifiable;
import java.util.Objects;

public class Category implements Identifiable<Long> {

    private Long id;
    private String name;
    private Category parent;

    // Constructor
    public Category(Long id, String name, Category parent) {
        this.id = id;
        this.name = name;
        this.parent = parent;
    }

    // Getters
    @Override
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getParent() {
        return parent;
    }

    // Equals based on id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category)) return false;

        Category other = (Category) o;
        return Objects.equals(id, other.id);
    }

    // HashCode based on id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // ToString
    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", parent=" + (parent != null ? parent.getName() : null) +
                '}';
    }
}

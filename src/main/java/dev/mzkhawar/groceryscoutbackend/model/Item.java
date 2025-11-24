package dev.mzkhawar.groceryscoutbackend.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Item {

    @Id @GeneratedValue
    private Long id;

    String name;
    String category;

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL)
    private List<Price> prices = new ArrayList<>();

    protected Item() {}

    public Item(Builder builder) {
        this.name = builder.name;
        this.category = builder.category;
    }

    public static class Builder {
        private String name;
        private String category;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Item build() {
            return new Item(this);
        }

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<Price> getPrices() {
        return prices;
    }
}

package dev.mzkhawar.groceryscoutbackend.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Store {

    @Id @GeneratedValue
    private Long id;

    String name;

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL)
    private List<Price> prices = new ArrayList<>();

    protected Store() {}

    public Store(Builder builder) {
        this.name = builder.name;
    }

    public static class Builder {
        private String name;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Store build() {
            return new Store(this);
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

    public List<Price> getPrices() {
        return prices;
    }
}

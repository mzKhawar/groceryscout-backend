package dev.mzkhawar.groceryscoutbackend.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Price {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    @ManyToOne
    @JoinColumn(name = "store_id")
    Store store;

    private BigDecimal price;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal unitPrice;
    private LocalDateTime updatedAt;

    protected Price() {}

    public Price(Builder builder) {
        this.item = builder.item;
        this.store = builder.store;
        this.price = builder.price;
        this.quantity = builder.quantity;
        this.unit = builder.unit;
        this.unitPrice = builder.unitPrice;
        this.updatedAt = builder.updatedAt;
    }

    public static class Builder {
        private Item item;
        private Store store;
        private BigDecimal price;
        private BigDecimal quantity;
        private String unit;
        private BigDecimal unitPrice;
        private LocalDateTime updatedAt;

        public Builder item(Item item) {
            this.item = item;
            return this;
        }

        public Builder store(Store store) {
            this.store = store;
            return this;
        }

        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Price build() {
            return new Price(this);
        }
    }

    public Long getId() {
        return id;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

package org.acme.store.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue
    public Long id;

    @ManyToOne
    public Customer customer;

    @ManyToOne
    public Product product;

    public LocalDate orderDate;
}

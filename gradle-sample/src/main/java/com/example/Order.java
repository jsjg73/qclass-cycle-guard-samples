package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * 주문 엔티티.
 *
 * <p>QOrder는 QCustomer를 참조하는 필드를 가지므로,
 * QCustomer도 QOrder를 참조하면 순환이 생긴다.</p>
 */
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue
    private Long id;

    private String itemName;

    /** QOrder → QCustomer 의존 생성 */
    @ManyToOne
    private Customer customer;
}

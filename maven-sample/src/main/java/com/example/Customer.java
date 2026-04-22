package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * 고객 엔티티.
 *
 * <p>QCustomer는 QOrder를 참조하는 필드를 가지므로,
 * QOrder도 QCustomer를 참조하면 순환이 생긴다.</p>
 */
@Entity
public class Customer {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    /** QCustomer → QOrder 의존 생성 → QOrder ↔ QCustomer 순환 */
    @ManyToOne
    private Order latestOrder;
}

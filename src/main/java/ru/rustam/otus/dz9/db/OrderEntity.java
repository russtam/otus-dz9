package ru.rustam.otus.dz9.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "order_tbl")
@NoArgsConstructor
@Getter
@Setter
@ToString
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_date")
    private String orderDate;

    @Column(name = "order_price")
    private BigDecimal orderPrice;

    @Column(name = "delivery_address")
    private String deliveryAddress;

}

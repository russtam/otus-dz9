package ru.rustam.otus.dz9.models;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class OrderDto implements Serializable {

    private Long id;

    private String orderDate;
    private BigDecimal orderPrice;
    private String deliveryAddress;

}

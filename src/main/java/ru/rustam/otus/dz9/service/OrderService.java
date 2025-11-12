package ru.rustam.otus.dz9.service;

import ru.rustam.otus.dz9.db.OrderEntity;

public interface OrderService {

    OrderEntity createOrder(OrderEntity order);

    OrderEntity getOrder(Long id);

}

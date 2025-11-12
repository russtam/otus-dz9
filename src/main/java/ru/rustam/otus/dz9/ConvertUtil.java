package ru.rustam.otus.dz9;

import lombok.experimental.UtilityClass;
import ru.rustam.otus.dz9.db.OrderEntity;
import ru.rustam.otus.dz9.models.OrderDto;

@UtilityClass
public class ConvertUtil {

    public OrderEntity convert(OrderDto src) {
        OrderEntity dst = new OrderEntity();
        dst.setId(src.getId());
        dst.setOrderDate(src.getOrderDate());
        dst.setOrderPrice(src.getOrderPrice());
        dst.setDeliveryAddress(src.getDeliveryAddress());
        return dst;
    }

    public OrderDto convert(OrderEntity src) {
        OrderDto dst = new OrderDto();
        dst.setId(src.getId());
        dst.setOrderDate(src.getOrderDate());
        dst.setOrderPrice(src.getOrderPrice());
        dst.setDeliveryAddress(src.getDeliveryAddress());
        return dst;
    }

}

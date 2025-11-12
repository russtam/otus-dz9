package ru.rustam.otus.dz9.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import ru.rustam.otus.dz9.ConvertUtil;
import ru.rustam.otus.dz9.models.OrderDto;
import ru.rustam.otus.dz9.service.OrderService;

@RestController
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/order")
    @Cacheable(value = "createOrderCache", key = "#xRequestId")
    public OrderDto createOrder(@RequestBody OrderDto user,
                                @RequestHeader("X-Request-ID") String xRequestId) {
        var savedEntity = orderService.createOrder(ConvertUtil.convert(user));
        return ConvertUtil.convert(savedEntity);
    }

    @GetMapping("/order/{orderId}")
    public OrderDto getOrder(@PathVariable long orderId) {
        var userDto = orderService.getOrder(orderId);
        return ConvertUtil.convert(userDto);
    }

}

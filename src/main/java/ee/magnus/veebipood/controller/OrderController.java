package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.dto.ParcelMachine;
import ee.magnus.veebipood.dto.PaymentLink;
import ee.magnus.veebipood.entity.Order;
import ee.magnus.veebipood.entity.Product;
import ee.magnus.veebipood.repository.OrderRepository;
import ee.magnus.veebipood.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    private final OrderRepository orderRepository;
    private final OrderService orderService;

    @GetMapping("orders")
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @PostMapping("orders")
    public PaymentLink saveOrder(@RequestBody List<Product> products){

        Order order = orderService.saveOrder(products);
        return orderService.makePayent(order.getId(), order.getTotal());
    }

    @GetMapping("parcelmachines")
    public List<ParcelMachine> getParcelMachines(@RequestParam String country) {
        return orderService.getParcelMachines(country);

    }
}

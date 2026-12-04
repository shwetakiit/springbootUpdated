package shweta.kumari.MySpringbootApp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.model.Order;
import shweta.kumari.MySpringbootApp.model.Recipe;
import shweta.kumari.MySpringbootApp.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private   OrderRepository orderRepository;

    public Order getOrderById(Long id) {
        return (Order) orderRepository.findById(id)
                .orElseThrow(() ->
                             new RuntimeException("Order not found: " + id));
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }
}

package shweta.kumari.MySpringbootApp.rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import shweta.kumari.MySpringbootApp.dto.OrderResponseV1;
import shweta.kumari.MySpringbootApp.model.Order;
import shweta.kumari.MySpringbootApp.service.OrderService;

@RestController
@RequestMapping("/order/v1")
public class OrderControllerV1 {

    @Autowired
OrderService orderService;

    @GetMapping("/{id}")
public OrderResponseV1 getOrder(@PathVariable Long id){
        Order order= (Order) orderService.getOrderById(id);
       return new OrderResponseV1(order.getId(),order.getCustomerName(),order.getTotalAmount(),order.getStatus());
}

    @PostMapping("/add")
    public Order createOrder(@RequestBody Order order){
        return  orderService.createOrder(order);
    }

}

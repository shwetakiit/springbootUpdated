package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import shweta.kumari.MySpringbootApp.dto.OrderItemV2;
import shweta.kumari.MySpringbootApp.dto.OrderResponseV2;
import shweta.kumari.MySpringbootApp.dto.PaymentV2;
import shweta.kumari.MySpringbootApp.dto.PricingV2;
import shweta.kumari.MySpringbootApp.model.Order;
import shweta.kumari.MySpringbootApp.model.Recipe;
import shweta.kumari.MySpringbootApp.service.OrderService;

@RestController
@RequestMapping("/order/v2")
public class OrderControllerV2 {

    @Autowired
    OrderService orderService;

    @GetMapping("/{id}")
    OrderResponseV2 getOrder(@PathVariable Long id){
        Order order= (Order) orderService.getOrderById(id);

        OrderResponseV2.Customer customer=new OrderResponseV2.Customer(order.getCustomerId(),order.getCustomerName());
        OrderItemV2 orderItemV2=new OrderItemV2(order.getProductId(),order.getProductName(),order.getQuantity(),order.getUnitPrice());
        PricingV2 pricingV2=new PricingV2(order.getTotalAmount(),order.getDiscount(),order.getTax(),order.getDeliveryCharges());
        PaymentV2 paymentV2=new PaymentV2(order.getPaymentMethod(),order.getPaymentStatus());

        return  new OrderResponseV2(order.getId(),customer,orderItemV2,pricingV2,paymentV2,order.getStatus(),order.getEstimatedDeliveryDate());
    }

/*    @PostMapping("/add")
    public Order createOrder(@RequestBody Order order){
        return  orderService.createOrder(order);
    }*/
}

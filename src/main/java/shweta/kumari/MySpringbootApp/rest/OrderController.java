package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.dto.*;
import shweta.kumari.MySpringbootApp.model.Order;
import shweta.kumari.MySpringbootApp.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 1 Request parameter versioning
     */

    //Version 1
    //http://localhost:8080/my-app/order/1?version=1
    @GetMapping(value = "/{id}", params = "version=1")
    public OrderResponseV1 getOrderV1(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return new OrderResponseV1(order.getId(), order.getCustomerName(), order.getTotalAmount(), order.getPaymentStatus());
    }

    //Version 2
    //http://localhost:8080/my-app/order/1?version=2
    @GetMapping(value = "/{id}", params = "version=2")
    public OrderResponseV2 getOrderV2(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        OrderResponseV2.Customer customer = new OrderResponseV2.Customer(order.getCustomerId(), order.getCustomerName());
        OrderItemV2 itemV2 = new OrderItemV2(order.getProductId(), order.getProductName(), order.getQuantity(), order.getUnitPrice());
        PaymentV2 paymentV2 = new PaymentV2(order.getPaymentMethod(), order.getPaymentStatus());
        PricingV2 pricingV2 = new PricingV2(order.getTotalAmount(), order.getDiscount(), order.getTax(), order.getDeliveryCharges());
        return new OrderResponseV2(order.getId(), customer, itemV2, pricingV2, paymentV2, order.getStatus(), order.getEstimatedDeliveryDate());
    }

    /**
     * Custom Header Versioning
     */

    @GetMapping(value = "/{id}", headers = "X-API-VERSION=1")
    public OrderResponseV1 getOrderCustomeHeaderV1(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return new OrderResponseV1(order.getId(), order.getCustomerName(), order.getTotalAmount(), order.getPaymentStatus());
    }

    @GetMapping(value = "/{id}", headers = "X-API-VERSION=2")
    public OrderResponseV2 getOrderCustomeHeaderV2(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        OrderResponseV2.Customer customer = new OrderResponseV2.Customer(order.getCustomerId(), order.getCustomerName());
        OrderItemV2 itemV2 = new OrderItemV2(order.getProductId(), order.getProductName(), order.getQuantity(), order.getUnitPrice());
        PaymentV2 paymentV2 = new PaymentV2(order.getPaymentMethod(), order.getPaymentStatus());
        PricingV2 pricingV2 = new PricingV2(order.getTotalAmount(), order.getDiscount(), order.getTax(), order.getDeliveryCharges());
        return new OrderResponseV2(order.getId(), customer, itemV2, pricingV2, paymentV2, order.getStatus(), order.getEstimatedDeliveryDate());
    }

    /**
     * Media type versioning (content negotiation)
     */

     /* http://localhost:8080/my-app/order/2
    Accept  application/vnd.company.customer-v1+json*/
    @GetMapping(value = "/{id}", produces = "application/vnd.company.customer-v1+json")
    public OrderResponseV1 getOrderMediaTypeVersionV1(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return new OrderResponseV1(order.getId(), order.getCustomerName(), order.getTotalAmount(), order.getPaymentStatus());
    }

    /* http://localhost:8080/my-app/order/2
Accept  application/vnd.company.customer-v2+json*/
    @GetMapping(value = "/{id}", produces = "application/vnd.company.customer-v2+json")
    public OrderResponseV2 getOrderMediaTypeVersionV2(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        OrderResponseV2.Customer customer = new OrderResponseV2.Customer(order.getCustomerId(), order.getCustomerName());
        OrderItemV2 itemV2 = new OrderItemV2(order.getProductId(), order.getProductName(), order.getQuantity(), order.getUnitPrice());
        PaymentV2 paymentV2 = new PaymentV2(order.getPaymentMethod(), order.getPaymentStatus());
        PricingV2 pricingV2 = new PricingV2(order.getTotalAmount(), order.getDiscount(), order.getTax(), order.getDeliveryCharges());
        return new OrderResponseV2(order.getId(), customer, itemV2, pricingV2, paymentV2, order.getStatus(), order.getEstimatedDeliveryDate());
    }
}

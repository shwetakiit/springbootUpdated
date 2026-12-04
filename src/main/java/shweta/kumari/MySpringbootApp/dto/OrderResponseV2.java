package shweta.kumari.MySpringbootApp.dto;

import java.time.LocalDate;

public record OrderResponseV2(Long orderId, Customer customer, OrderItemV2 item , PricingV2 pricing,
                             PaymentV2 payment, String orderStatus, LocalDate estimateDeliveryDate){
    public record Customer(Long customerID,String name){
    }
}

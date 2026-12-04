package shweta.kumari.MySpringbootApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import shweta.kumari.MySpringbootApp.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
}

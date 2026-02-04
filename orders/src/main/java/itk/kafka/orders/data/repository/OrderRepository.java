package itk.kafka.orders.data.repository;

import itk.kafka.orders.data.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface OrderRepository extends JpaRepository<Order, UUID> {
}
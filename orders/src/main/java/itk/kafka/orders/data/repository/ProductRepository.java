package itk.kafka.orders.data.repository;

import itk.kafka.orders.data.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface ProductRepository extends JpaRepository<Product, UUID> {
	
	List<Product> findAllByIdIn(List<UUID> ids);
}
package itk.kafka.orders.service;

import itk.kafka.orders.data.dto.request.ProductRequestDto;
import itk.kafka.orders.data.dto.response.ProductResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface ProductService {
	
	ProductResponseDto create(ProductRequestDto request);
	ProductResponseDto getById(UUID id);
	List<ProductResponseDto> getAllByIds(List<UUID> ids);
}
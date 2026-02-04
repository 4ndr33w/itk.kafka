package itk.kafka.orders.service.impl;

import itk.kafka.orders.data.dto.request.ProductRequestDto;
import itk.kafka.orders.data.dto.response.ProductResponseDto;
import itk.kafka.orders.data.entity.Product;
import itk.kafka.orders.data.mapper.ProductMapper;
import itk.kafka.orders.data.repository.ProductRepository;
import itk.kafka.orders.exception.ProductNotFoundException;
import itk.kafka.orders.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
	
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	
	@Override
	@Transactional
	public ProductResponseDto create(ProductRequestDto request) {
		Product newProduct = productMapper.toEntity(request);
		Product savedProduct = productRepository.save(newProduct);
		
		return productMapper.toDto(savedProduct);
	}
	
	@Override
	@Transactional(readOnly = true)
	public ProductResponseDto getById(UUID id) {
		Product existingProduct = productRepository.findById(id).orElseThrow(
				() -> new ProductNotFoundException("Не найден продукт с id: %s".formatted(id))
		);
		
		return productMapper.toDto(existingProduct);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponseDto> getAllByIds(List<UUID> ids) {
		List<Product> products = productRepository.findAllById(ids);
		
		return products.stream()
				.map(productMapper::toDto)
				.toList();
	}
}
package itk.kafka.orders.controller.impl;

import itk.kafka.orders.controller.ProductController;
import itk.kafka.orders.data.dto.request.ProductRequestDto;
import itk.kafka.orders.data.dto.response.ProductResponseDto;
import itk.kafka.orders.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class ProductControllerImpl implements ProductController {
	
	private final ProductService productService;
	
	@Override
	public ResponseEntity<ProductResponseDto> create(@Valid ProductRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(request));
	}
	
	@Override
	public ResponseEntity<ProductResponseDto> getById(UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(productService.getById(id));
	}
	
	@Override
	public ResponseEntity<List<ProductResponseDto>> getByIds(List<UUID> ids) {
		return ResponseEntity.status(HttpStatus.OK).body(productService.getAllByIds(ids));
	}
}
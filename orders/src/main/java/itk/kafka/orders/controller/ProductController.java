package itk.kafka.orders.controller;

import itk.kafka.orders.data.dto.request.ProductRequestDto;
import itk.kafka.orders.data.dto.response.ProductResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/products")
public interface ProductController {
	
	@PostMapping
	ResponseEntity<ProductResponseDto> create(@RequestBody ProductRequestDto request);
	
	@GetMapping("/{id}")
	ResponseEntity<ProductResponseDto> getById(@PathVariable UUID id);
	
	@PostMapping("/ids")
	ResponseEntity<List<ProductResponseDto>> getByIds(@RequestBody @Valid List<UUID> ids);
}
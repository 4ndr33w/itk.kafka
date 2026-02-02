package itk.kafka.orders.data.mapper;

import itk.kafka.orders.data.dto.request.ProductRequestDto;
import itk.kafka.orders.data.dto.response.ProductResponseDto;
import itk.kafka.orders.data.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
	
	Product toEntity(ProductRequestDto request);
	ProductResponseDto toDto(Product entity);
}
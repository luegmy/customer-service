package com.gage.customer.service.mapper;

import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.persistence.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerMapper CUSTOMER_MAPPER = Mappers.getMapper(CustomerMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "region.id", ignore = true)
    CustomerEntity toCustomerEntity(CustomerDTO customerDTO);

    CustomerDTO toCustomerDTO(CustomerEntity customerEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "region.id", ignore = true)
    void updateEntityFromDto(CustomerDTO dto, @MappingTarget CustomerEntity entity);
}

package tech.vishal.mapper;

import org.modelmapper.ModelMapper;

import tech.vishal.dto.UserDto;
import tech.vishal.entity.UserEntity;

public class UserMapper {

	private final static ModelMapper mapper = new ModelMapper();
	
	public static UserDto convertToDto(UserEntity entity) {
		return mapper.map(entity, UserDto.class);
	}
	
	public static UserEntity convertToEntity(UserDto dto) {
		return mapper.map(dto, UserEntity.class);
	}
	
	
}

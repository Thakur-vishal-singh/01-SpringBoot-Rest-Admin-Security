package tech.vishal.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.vishal.dto.UserDto;
import tech.vishal.entity.User;

@Mapper
public interface MapStruct{

	MapStruct INSTANCE = Mappers.getMapper(MapStruct.class);
	
	UserDto convertToDto(User user);
	
	User convertToUser(UserDto userDto);
	
}

package tech.vishal.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import tech.vishal.dto.UserDto;
import tech.vishal.entity.User;

public class ObjectMap { // we no need to add the any dependency to set but som

	private final static ObjectMapper OBJECT_MAPPER = new ObjectMapper();
	
	public static User convertToEntity(UserDto dto) {
		return OBJECT_MAPPER.convertValue(dto, User.class);
	}
	
	public static UserDto convertToDto(User user) {
		return OBJECT_MAPPER.convertValue(user, UserDto.class);
	}
	
	
	// Convert any object to JSON string
    public static String convertObjectToJson(Object obj) throws JsonProcessingException {
        return OBJECT_MAPPER.writeValueAsString(obj);
    }
	
}

package tech.vishal.mapper;

import org.modelmapper.ModelMapper;

import tech.vishal.dto.EmployeeDto;
import tech.vishal.entity.Employee;


public class EmployeeMapper {

	private final static ModelMapper MODELMAPPER = new ModelMapper();
	
	public static Employee convertToEntity(EmployeeDto dto) {
		return MODELMAPPER.map(dto, Employee.class);
	}
	
	public static EmployeeDto convertToDto(Employee emp) {
		return MODELMAPPER.map(emp, EmployeeDto.class);
	}
	
	
}

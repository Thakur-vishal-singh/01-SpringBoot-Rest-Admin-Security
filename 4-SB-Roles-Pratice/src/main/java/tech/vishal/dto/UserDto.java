package tech.vishal.dto;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.vishal.entity.Roles;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
	 private Integer id;
	    private String userName;
	    private String email;
	    private String phno;
	    private Short age;
	    private LocalDateTime createdAt;
	    private LocalDateTime updatedAt;
	    private Set<Roles> roles;
}

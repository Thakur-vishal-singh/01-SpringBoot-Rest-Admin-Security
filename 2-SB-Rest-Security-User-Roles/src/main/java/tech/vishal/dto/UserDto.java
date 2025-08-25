package tech.vishal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tech.vishal.entity.Role;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    public String name;
    public String number;
    public String email;
    public String password;
    public double salary;
    public int age;
    public Role role; // SUPER_ADMIN, ADMIN, USER
}

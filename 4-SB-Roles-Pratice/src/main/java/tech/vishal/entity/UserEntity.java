package tech.vishal.entity;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name="userRoles_1")
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String userName;
	private String email;
	private String phno;
	private Short age;
	private String password;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name="userRolesMap", joinColumns= @JoinColumn(name="user_id"))
	@Enumerated(EnumType.STRING)
	private Set<Roles> roles;
	
	
	
}
/*

This is the most interesting part:

@ElementCollection → used when storing a collection of basic values (not entities).

fetch = FetchType.EAGER → loads roles immediately with the user (not lazy).

@CollectionTable → maps the collection into a separate table called userRolesMap.

That table will have user_id (FK to this user) + roles column.

@Enumerated(EnumType.STRING) → stores the Roles enum as a string ("ADMIN", "USER", etc.) instead of numeric ordinal.

Set<Roles> → ensures unique roles per user.

So effectively, you’ll get two tables:

userRoles_1 (main user table)

userRolesMap (mapping table: user_id → role)

Example of how it looks:

userRoles_1

id	userName			email			phno	age	password	createdAt	updatedAt
1	Vishal	  		v@gmail.com	99999	25		xyz 				----				----


userRolesMap

user_id			roles
1					ADMIN
2					USER




*/
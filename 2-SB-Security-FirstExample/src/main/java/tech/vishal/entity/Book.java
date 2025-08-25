package tech.vishal.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Table(name="book1")
@Entity
public class Book {

	@NotNull(message="Id must Not be Null")
	@Id
   private	Integer id;
	
 @NotNull(message="Title must not be null")
 @Size(min = 2, message="Title must be at least 2 characters")
  private String title;
 
 @NotNull(message="Author Must Not be null")
  private Double price;
	
}

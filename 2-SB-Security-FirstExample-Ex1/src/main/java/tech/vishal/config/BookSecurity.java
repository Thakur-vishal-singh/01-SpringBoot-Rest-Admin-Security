package tech.vishal.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity // Enables Spring Security’s web security support
public class BookSecurity {

	
	@Autowired // this is called the field injection
	DataSource dataSource;// this inject the data source object into the this field 
	
//	@Autowired
//	PasswordEncoder passwordEncoder;
	// this class have the encode method 
	
	@Bean // securityFilterChain is the interface so we should return the implementation class that is the HttpSecurity
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		// Customizer is the function interface it is the call back interface which return the no result 
		http.authorizeHttpRequests(authorize -> authorize
											.requestMatchers(HttpMethod.GET, "/book/api/**", "/book/api/allBook").authenticated() // Anyone with a valid login can access GET endpoints
											.requestMatchers(HttpMethod.DELETE, "book/api/delete/**").hasAnyRole("ADMIN") // Only users with ADMIN role can delete
											.requestMatchers(HttpMethod.POST, "book/api/saveBook").hasAnyRole("MANAGER") // Only MANAGERs can POST new books
											.anyRequest().authenticated() // All other requests require authentication
		)
				.formLogin(Customizer.withDefaults());  // Enables default login page
				http.csrf(csrf-> csrf.disable()); // cross side request forgery // Disable CSRF protection (important for APIs or Postman testing)
		return http.build();	// Builds the filter chain and returns it
	}
	
//	@Bean  //{this method called the in memory data } user details not should keep in the code because anyone can see this so now we should implement other bean 
//	public UserDetailsService userDetails() {
//// 						userName,password,  PasswordEncoder have encode method that will store in hasCode,   Role for the access it 
//		UserDetails admin = User.withUsername("Jhon")
//												.password(passwordEncoder().encode("Jhon@123"))
//												.roles("ADMIN")
//												.build();
////		 it has the saltvalue and that hasCode apply for the two times we will get the 128 bit hasCode for this that will store in the db 
//		UserDetails manager = User.withUsername("Alice")
//													.password(passwordEncoder().encode("Alice@123"))
//													.roles("MANAGER")
//													.build();
//		return new InMemoryUserDetailsManager(admin, manager);
//	}
	
	
	
	// here we are pass by the reference if we change anything inside the method it will effect the actual object also  
	// Optional: Used if you want to manually configure authentication
		public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
			auth.jdbcAuthentication()  // Tells Spring Security to use JDBC for authentication
				.dataSource(dataSource) // Uses the injected DataSource
				.passwordEncoder(passwordEncoder()); // Encodes passwords for comparison
			// Spring will query the default tables: "users" and "authorities"
		}// for this method we should implement the two table in the db for one user(parent) feild in the table username primary key,password, enqand authority(child)
	
		
		
		
		@Bean
		public UserDetailsService userDetailsService() {
			// JdbcUserDetailsManager connects Spring Security with the DB using the schema (user and authorities)
			// It automatically handles user lookups
			JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
			return users;
		}
	
		
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		// BCrypt is the standard strong password hashing algorithm
		// Encoded passwords will look like: $2a$10$somethingHashed
		return new BCryptPasswordEncoder();
	}
	
	
}


/*
 *  pre tables need to run this 
 *  this is the two table  we create in the mySql 
  
create table users(
	username varchar(50) primary key,	-- for the user name and it's should be unique or the primary key 
	password varchar(200) not null,		-- this is save encoded password 
	enabled boolean not null			-- for user active or not ?
);

create table authorities(
username varchar(50),
authority varchar(50),
constraint fk_authorities_users foreign key(username) references users(username)
);


we are using the spring jdbc api to insert it the data the application name we did to insert it   /1-SB-Security-FirstExample-Ex1-DataPreparation
 add the dependency jdbc api not the spring data jdbc 
 
 * 
 * 
 */

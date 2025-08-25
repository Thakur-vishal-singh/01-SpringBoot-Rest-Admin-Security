package tech.vishal.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class MyAppRunner implements ApplicationRunner {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub

		BCryptPasswordEncoder bCrypt = new BCryptPasswordEncoder();
		
		String insert_user = "Insert into users(username, password, enabled) value(?,?,?)";
		String insert_Authoritites = "insert into authorities(username, authority) values(?,?)";
		
		
		jdbcTemplate.update(insert_user, "Jhon", bCrypt.encode("Jhon@123"), true);
		jdbcTemplate.update(insert_user, "Allen", bCrypt.encode("Allen@123"), false);
		jdbcTemplate.update(insert_user, "Alice", bCrypt.encode("Alice@123"), true);
		jdbcTemplate.update(insert_user, "David", bCrypt.encode("David@123"), false);
		jdbcTemplate.update(insert_user, "Mark", bCrypt.encode("Mark@123"), true);

		
		 jdbcTemplate.update(insert_Authoritites,"Jhon","ROLE_ADMIN");
		 jdbcTemplate.update(insert_Authoritites,"Allen","ROLE_MANAGER");
		 jdbcTemplate.update(insert_Authoritites,"Alice","ROLE_MANAGER");
		 jdbcTemplate.update(insert_Authoritites,"David","ROLE_ADMIN");
		 jdbcTemplate.update(insert_Authoritites,"Mark","ROLE_LEAD");

		 

		
	}

}

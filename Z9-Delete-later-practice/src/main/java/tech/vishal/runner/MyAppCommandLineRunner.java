package tech.vishal.runner;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import tech.vishal.model.Authonticat;
import tech.vishal.model.User;

//@Component
public class MyAppCommandLineRunner implements ApplicationRunner {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub

		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

//		List<User> user = Arrays.asList(
//
//				new User("vishal", encoder.encode("vishal@123"), false),
//				new User("vishal singh", encoder.encode("vishalsingh@123"), true),
//				new User("sudha", encoder.encode("sudha"), false),
//				new User("sidha singh", encoder.encode("sudhaSingh"), true)
//
//		);
//
//
//		String queryForUser = "insert into user1(username,password,enabled) values(?,?,?)";
//
//		for (User dataUser : user) {
//			jdbcTemplate.update(queryForUser, dataUser.getUsername(), dataUser.getPassword(), dataUser.getEnabled());
//			System.out.println(dataUser.getUsername() + "" + dataUser.getPassword() + ""
//					+ dataUser.getEnabled());
//		}

		List<Authonticat> authonticats = Arrays.asList(
				
				new Authonticat("vishal", "ROlE_USER"),
				new Authonticat("vishal singh", "ROLE_ADMIN"),
				new Authonticat("sudha", "ROLE_ADMIN"),
				new Authonticat("sidha singh", "SUPER_ADMIN")
				
				);

		String queryForAuthicated = "insert into authorities1(username,authority) values(?,?)";

		for (Authonticat dataAuth : authonticats) {
			jdbcTemplate.update(queryForAuthicated,dataAuth.getUsername(),dataAuth.getAuthority());
			System.out.println( dataAuth.getUsername() + "" + dataAuth.getAuthority());

		}

	}

}

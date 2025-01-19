package com.exam;

import com.exam.entity.Role;
import com.exam.entity.User;
import com.exam.entity.UserRole;
import com.exam.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class ExamPortalApplication implements CommandLineRunner {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {

		SpringApplication.run(ExamPortalApplication.class, args);

	}
BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	@Override
	public void run(String... args) throws Exception {
		System.out.println("ExamPortalApplication.class---------->Running ");

//		User user=new User();
//		user.setFirstname("Sonu Kumar");
//		user.setLastName("Pandit");
//		user.setUserName("sonu123");
//		user.setPassword("abc");
//		user.setEmail("abc@gmail.com");
//		user.setProfile("default.png");
//
//
//		Role role1=new Role();
//		role1.setRoleId(44L);
//		role1.setRoleName("ADMIN");
//
//		Set<UserRole> setUserRole=new HashSet<>();
//		UserRole userRole=new UserRole();
//		userRole.setRole(role1);
//		userRole.setUser(user);
//
//		setUserRole.add(userRole);
//
//		User user1 = this.userService.createUser(user, setUserRole);
//
//		System.out.println(user1.getUserName());

	}
}

package org.jsp.springbootthird.repository;

import org.jsp.springbootthird.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository  extends JpaRepository<User, Integer>
{
	
	@Query("SELECT u FROM User u WHERE u.email = ?1")
	public User login(String email);
}

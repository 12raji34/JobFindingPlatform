package com.JobFindingPlatform.Entity;

import javax.persistence.*;

import com.JobFindingPlortal.Enum.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
 
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	private String username;
	
	@Column(unique=true)
	private String userEmail;
	
	private String password;
	private Role role;
}

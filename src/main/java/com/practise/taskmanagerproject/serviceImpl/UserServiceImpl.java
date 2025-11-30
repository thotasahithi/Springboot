package com.practise.taskmanagerproject.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.practise.taskmanagerproject.entity.Users;
import com.practise.taskmanagerproject.payload.UsersDto;
import com.practise.taskmanagerproject.repository.UserRepository;
import com.practise.taskmanagerproject.services.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Override
	public UsersDto createUser(UsersDto usersDto) {
		// TODO Auto-generated method stub
		usersDto.setPassword(passwordEncoder.encode(usersDto.getPassword()));
		Users user = userDtoToEntity(usersDto);
		Users savedUsers = userRepository.save(user);
		
		return entityToUserDto(savedUsers);
	}
	private Users userDtoToEntity(UsersDto usersDto) {
		Users users = new Users();
		users.setName(usersDto.getName());
		users.setEmail(usersDto.getEmail());
		users.setPassword(usersDto.getPassword());

		return users;
	}

	private UsersDto entityToUserDto(Users saveduser) {
		UsersDto userDto = new UsersDto();
		userDto.setId(saveduser.getId());
		userDto.setName(saveduser.getName());
		userDto.setEmail(saveduser.getEmail());
		userDto.setPassword(saveduser.getPassword());
		
		return userDto;
		
	}

}

package com.practise.taskmanagerproject.serviceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practise.taskmanagerproject.entity.Task;
import com.practise.taskmanagerproject.entity.Users;
import com.practise.taskmanagerproject.exceptions.ApiException;
import com.practise.taskmanagerproject.exceptions.TaskNotFound;
import com.practise.taskmanagerproject.exceptions.UserNotFound;
import com.practise.taskmanagerproject.payload.TaskDto;
import com.practise.taskmanagerproject.repository.TaskRepository;
import com.practise.taskmanagerproject.repository.UserRepository;
import com.practise.taskmanagerproject.services.TaskService;

import jakarta.transaction.Transactional;


@Service
public class TaskServiceImpl implements TaskService{
	
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private TaskRepository taskRepo;
	
	@Override
	public TaskDto saveTask(Long userid, TaskDto taskDto) {
		Users user = userRepo.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User Id %d not found",userid))
				);
		Task task = modelMapper.map(taskDto, Task.class);
		task.setUsers(user);
		Task savedTask = taskRepo.save(task);
		return modelMapper.map(savedTask, TaskDto.class);
	}

	@Override
	public List<TaskDto> getAllTasks(Long userid) {
		userRepo.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("Tasks for User Id %d not found",userid))
				);
		 List<Task> tasks = taskRepo.findAllByUsersId(userid);		
		return tasks.stream().map(
				task -> modelMapper.map(task, TaskDto.class)
				).collect(Collectors.toList());
	}

	@Override
	public TaskDto getTask(Long userid, Long taskid) {
		Users user = userRepo.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User Id %d not found",userid))
				);
		Task task = taskRepo.findById(taskid).orElseThrow(
				() -> new TaskNotFound(String.format("Task %d of User %d not found", taskid, userid))
				);
		
		if(user.getId() != task.getUsers().getId()) {
			throw new ApiException(String.format("Task %d is not found for User %d", taskid, userid));
		}
		
		return modelMapper.map(task, TaskDto.class);
	}

	@Transactional
	@Override
	public void deleteTask(Long userid, Long taskid) {
		Users user = userRepo.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User Id %d not found",userid))
				);
		Task task = taskRepo.findById(taskid).orElseThrow(
				() -> new TaskNotFound(String.format("Task %d of User %d not found", taskid, userid))
				);
		if(user.getId() != task.getUsers().getId()) {
			throw new ApiException(String.format("Task %d is not found for User %d", taskid, userid));
		}
		
		taskRepo.deleteAllById(taskid);
	}

}

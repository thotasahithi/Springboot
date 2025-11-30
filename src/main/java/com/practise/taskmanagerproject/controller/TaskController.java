package com.practise.taskmanagerproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practise.taskmanagerproject.payload.TaskDto;
import com.practise.taskmanagerproject.services.TaskService;

@RestController
@RequestMapping("/api")
public class TaskController {
	
	@Autowired
	private TaskService taskservice;
	
	@PostMapping("/{userid}/tasks")
	public ResponseEntity<TaskDto> saveTask(
			@PathVariable(name= "userid") Long userid, 
			@RequestBody TaskDto taskDto){
		return new ResponseEntity<TaskDto>(taskservice.saveTask(userid, taskDto),HttpStatus.CREATED);
	}

	@PreAuthorize(value="ROLE_ADMIN")
	@GetMapping("{userid}/tasks")
	public ResponseEntity<List<TaskDto>> getAllTasks(
			@PathVariable(name= "userid") Long userid
			){
		return new ResponseEntity<>(taskservice.getAllTasks(userid),HttpStatus.OK);
 
	}
	
	@GetMapping("{userid}/tasks/{taskid}")
	public ResponseEntity<TaskDto> getTask(
			@PathVariable(name= "userid") Long userid,
			@PathVariable(name= "taskid") Long taskid

			){
		return new ResponseEntity<>(taskservice.getTask(userid,taskid),HttpStatus.OK);
 
	}
	@PreAuthorize(value="ROLE_ADMIN")
	@DeleteMapping("{userid}/tasks/{taskid}")
	public ResponseEntity<String> deleteTask(
			@PathVariable(name= "userid") Long userid,
			@PathVariable(name= "taskid") Long taskid

			){
		taskservice.deleteTask(userid, taskid);
		return new ResponseEntity<>(String.format("Task %d of User %d is deleted", taskid, userid),HttpStatus.OK);
 
	}
	
}

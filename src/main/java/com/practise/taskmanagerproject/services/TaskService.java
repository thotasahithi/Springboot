package com.practise.taskmanagerproject.services;

import java.util.List;

import com.practise.taskmanagerproject.payload.TaskDto;

public interface TaskService {
	
	public TaskDto saveTask(Long userid, TaskDto taskDto);
	
	public List<TaskDto> getAllTasks(Long userid);
	
	public TaskDto getTask(Long userid, Long taskid);
	
	public void deleteTask(Long userid, Long taskid); 
	
	
}

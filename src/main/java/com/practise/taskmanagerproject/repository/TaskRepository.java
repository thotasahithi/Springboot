package com.practise.taskmanagerproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practise.taskmanagerproject.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

	List<Task> findAllByUsersId(Long userid);

	void deleteAllById(Long taskid);

}

package com.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.models.Tasks;
import com.repo.TaskRepo;

@Service
public class TaskServices {
	private final TaskRepo taskRepo;
	

	private TaskServices(TaskRepo taskRepo) {
		super();
		this.taskRepo = taskRepo;
	}


	public List<Tasks> getAllTasks() {
		// TODO Auto-generated method stub
		return taskRepo.findAll();
	}


	public void createTask(String title) {
		// TODO Auto-generated method stub
		Tasks task = new Tasks();
		task.setTitle(title);
		task.setCompleted(false);
		taskRepo.save(task);
		
	}


	public void deleteTasks(Long id) {
		// TODO Auto-generated method stub
		taskRepo.deleteById(id);
		
	}


	public void toggleTasks(Long id) {
		// TODO Auto-generated method stub
		Tasks task = taskRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
		task.setCompleted(!task.isCompleted());
		taskRepo.save(task);
		
	}

}

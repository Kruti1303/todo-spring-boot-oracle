package com.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.models.*;

public interface TaskRepo extends JpaRepository<Tasks,Long>{
  
}

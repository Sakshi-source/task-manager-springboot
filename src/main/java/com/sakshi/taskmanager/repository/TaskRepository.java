package com.sakshi.taskmanager.repository;

import com.sakshi.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCompleted(boolean completed);

    @Query("select t from Task t where lower(t.title) like lower(concat('%', :keyword, '%'))")
    List<Task> searchByTitle(@Param("keyword") String keyword);
}

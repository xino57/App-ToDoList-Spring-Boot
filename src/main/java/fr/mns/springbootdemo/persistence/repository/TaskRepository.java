package fr.mns.springbootdemo.persistence.repository;


import fr.mns.springbootdemo.persistence.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
}
package com.vannchhai.school.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.vannchhai.school.model.Task;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task create(String title, String description) {
        Task task = new Task(nextId.getAndIncrement(), title, description);
        tasks.put(task.getId(), task);
        return task;
    }

    public Optional<Task> update(Long id, String title, String description){
        return findById(id).map(task -> {
            task.setTitle(title);
            task.setDescription(description);
            return task;
        });
    }

    public Optional<Task> complete(Long id) {
        return findById(id).map(task -> {
            task.setCompleted(true);
            return task;
        });
    }

    public boolean delete(Long id) {
        return tasks.remove(id) != null;
    }
}

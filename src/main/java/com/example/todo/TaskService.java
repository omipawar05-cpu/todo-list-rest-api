package com.example.todo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

    // In-memory storage: data is lost when the application stops.
    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task create(String title, boolean completed) {
        Long id = nextId.getAndIncrement();
        Task task = new Task(id, title, completed);
        tasks.put(id, task);
        return task;
    }

    public Optional<Task> update(Long id, String title, boolean completed) {
        return Optional.ofNullable(
                tasks.computeIfPresent(id, (key, old) -> new Task(key, title, completed)));
    }

    public boolean delete(Long id) {
        return tasks.remove(id) != null;
    }
}

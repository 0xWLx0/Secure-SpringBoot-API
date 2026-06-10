package com.abdulhakim.secure_api.service;

import com.abdulhakim.secure_api.common.exception.ResourceNotFoundException;
import com.abdulhakim.secure_api.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public UserService() {
        create(new User(null, "admin", "admin@example.com", "ADMIN"));
        create(new User(null, "user1", "user1@example.com", "USER"));
    }

    public List<User> findAll() {
        return List.copyOf(store.values());
    }

    public User findById(Long id) {
        User user = store.get(id);
        if (user == null) {
            throw new ResourceNotFoundException("User", id);
        }
        return user;
    }

    public User create(User user) {
        long id = idGen.getAndIncrement();
        user.setId(id);
        store.put(id, user);
        return user;
    }
}

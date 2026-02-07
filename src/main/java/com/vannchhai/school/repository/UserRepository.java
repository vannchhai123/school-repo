package com.vannchhai.school.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.vannchhai.school.model.User;

@Repository
public class UserRepository {
    
    public static final List<User> USERS = new ArrayList<>();
    private long count = 2L;
    static {
        USERS.add(new User(1L, "Admin User", "admin@school.com", "1234"));
        USERS.add(new User(2L, "John Doe", "john.doe@school.com", "1e4234"));
        USERS.add(new User(3L, "Jane Smith", "jane.smith@school.com", "452345"));
        USERS.add(new User(4L, "Teacher One", "techer1@school.com", "adafads"));
        USERS.add(new User(5L, "Student One", "student1@school.com", "dafdagd"));
    }

    public List<User> findAll() {
        return USERS;
    }

    public Optional<User> findById(Long id) {
        return USERS.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }
    public User save(User user) {
        count++;
        user.setId(count);
        USERS.add(user);
        return user;
    }


    public void deleteById(Long id) {
        List<User> newList = USERS.stream().filter(u -> !u.getId().equals(id)).toList();
        USERS.clear();
        USERS.addAll(newList);
    }
}

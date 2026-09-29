package com.example.service;

import com.example.model.User;
import java.util.HashMap;
import java.util.Map;

public class UserService {
    
    // Единственное место хранения данных в памяти
    private static final Map<Integer, User> USER_DB = new HashMap<>();
    private static final Map<String, User> USER_BY_NAME = new HashMap<>();

    static {
        // Инициализация данных пользователей
        User u1 = new User(1, "alice", "alice@example.com", "pass123");
        User u2 = new User(2, "bob", "bob@test.org", "secret456");
        
        USER_DB.put(u1.getId(), u1);
        USER_DB.put(u2.getId(), u2);
        
        USER_BY_NAME.put(u1.getUsername(), u1);
        USER_BY_NAME.put(u2.getUsername(), u2);
    }

    // Метод для поиска пользователя по имени (используется при логине)
    public User findByUsername(String username) {
        return USER_BY_NAME.get(username);
    }

    // Метод для поиска пользователя по ID (используется в профиле)
    public User findById(int id) {
        return USER_DB.get(id);
    }
}
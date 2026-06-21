package com.library.service;

import com.library.dao.UserDao;
import com.library.model.User;
import com.library.util.ValidationUtil;
import java.sql.SQLException;

public class AuthService {

    private final UserDao userDao = new UserDao();

    public User login(String username, String password, String role) throws SQLException {
        if (ValidationUtil.isBlank(username) || ValidationUtil.isBlank(password) || ValidationUtil.isBlank(role)) {
            throw new IllegalArgumentException("Username, password, dan role wajib diisi.");
        }
        User user = userDao.authenticate(username.trim(), password.trim(), role.trim());
        if (user == null) {
            throw new IllegalArgumentException("Login gagal. Periksa username, password, atau role.");
        }
        return user;
    }
}
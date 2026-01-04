package com.cts.project.user.service;

import com.cts.project.user.model.User;
import com.cts.project.user.repository.UserRepository;
import com.cts.project.user.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(int id) {
        return userRepository.findById(id);
    }

    @Override
    public boolean createUser(User user) {
        try {
            if (userRepository.findByUsername(user.getUsername()).isPresent()) {
                System.out.println("User registration failed - Username already exists: " + user.getUsername());
                return false;
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("USER");
            userRepository.save(user);
            System.out.println("User registration successful: " + user.getUsername());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean createHotelManager(User user) {
        try {
            if (userRepository.findByUsername(user.getUsername()).isPresent()) {
                System.out.println("HotelManager registration failed - Username already exists: " + user.getUsername());
                return false;
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("HOTELMANAGER");
            userRepository.save(user);
            System.out.println("Hotel Manager registration successful: " + user.getUsername());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean createTravelAgent(User user) {
        try {
            if (userRepository.findByUsername(user.getUsername()).isPresent()) {
                System.out.println("TravelAgent failed - Username already exists: " + user.getUsername());
                return false;
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("TRAVELAGENT");
            userRepository.save(user);
            System.out.println("Travel Agent registration successful: " + user.getUsername());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User findById(Long userId) {
        return userRepository.findById(Math.toIntExact(userId)).orElse(null);
    }

    @Override
    public String authenticateUser(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (!userOpt.isPresent()) {
            System.out.println("No user found with username: " + username);
            return null;
        }
        User user = userOpt.get();
        if (passwordEncoder.matches(password, user.getPassword())) {
            return jwtUtil.generateToken(user.getUsername(), user.getRole(), user.getUserId());
        }
        System.out.println("Invalid password for username: " + username);
        return null;
    }

    @Override
    public User updateUser(int id, User userDetails) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            return userRepository.save(user);
        }
        return null;
    }

    @Override
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
}


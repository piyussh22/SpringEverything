package com.everything.user.service;

import com.everything.user.entity.ProviderDTO;
import com.everything.user.entity.User;
import com.everything.user.gateways.ProviderClient;
import com.everything.user.repository.UserRepository;
import jakarta.inject.Provider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
@Autowired
    private ProviderClient providerClient;

    public List<ProviderDTO> fetchProviders() {
        return providerClient.getAllProviders();
    }

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}

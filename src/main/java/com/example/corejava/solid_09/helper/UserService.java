package com.example.corejava.solid_09.helper;

public class UserService {

    private final UserRepository userRepository;

    private final EmailService emailService;

    public UserService(
            UserRepository userRepository,
            EmailService emailService) {

        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public void registerUser(String name) {

        userRepository.saveUser(name);

        emailService.sendEmail(name);
    }
}
package com.mtrace.mtrace_backend.service;

import com.mtrace.mtrace_backend.entity.Application;
import com.mtrace.mtrace_backend.entity.User;
import com.mtrace.mtrace_backend.repository.ApplicationRepository;
import com.mtrace.mtrace_backend.repository.UserRepository;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JarStorageService jarStorageService;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            UserRepository userRepository,
            JarStorageService jarStorageService) {

        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jarStorageService = jarStorageService;
    }

    public Application createApplication(
            String name,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found!")
                );

        Application application = new Application();

        application.setName(name);
        application.setStatus("UPLOADED");
        application.setUploadedAt(LocalDateTime.now());
        application.setUser(user);

        return applicationRepository.save(application);
    }
    public Application uploadApplication(
            String name,
            String email,
            MultipartFile file) throws IOException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found!")
                );

        String filePath = jarStorageService.storeFile(file);

        Application application = new Application();

        application.setName(name);
        application.setJarFileName(file.getOriginalFilename());
        application.setJarFilePath(filePath);
        application.setStatus("UPLOADED");
        application.setUploadedAt(LocalDateTime.now());
        application.setUser(user);

        return applicationRepository.save(application);
    }
    public Application getUserApplication(Long applicationId, String email) {

        Application application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found!")
                );

        if (!application.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied!");
        }

        return application;
    }
    public List<Application> getUserApplicationsByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found!")
                );

        return applicationRepository.findByUserId(user.getId());
    }
}
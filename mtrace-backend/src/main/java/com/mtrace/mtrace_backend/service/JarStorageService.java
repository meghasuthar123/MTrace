package com.mtrace.mtrace_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class JarStorageService {

    private final Path storageLocation =
            Paths.get("storage/uploads").toAbsolutePath().normalize();

    public JarStorageService() throws IOException {
        Files.createDirectories(storageLocation);
    }

    public String storeFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a JAR file!");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !originalName.toLowerCase().endsWith(".jar")) {
            throw new IllegalArgumentException("Only JAR files are allowed!");
        }

        String storedFileName =
                UUID.randomUUID() + ".jar";

        Path targetLocation =
                storageLocation.resolve(storedFileName).normalize();

        if (!targetLocation.startsWith(storageLocation)) {
            throw new IllegalArgumentException("Invalid file path!");
        }

        file.transferTo(targetLocation);

        return targetLocation.toString();
    }
}
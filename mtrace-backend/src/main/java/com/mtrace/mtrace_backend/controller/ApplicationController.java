package com.mtrace.mtrace_backend.controller;

import com.mtrace.mtrace_backend.dto.ApplicationResponse;
import com.mtrace.mtrace_backend.entity.Application;
import com.mtrace.mtrace_backend.service.ApplicationService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.http.MediaType;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<ApplicationResponse> createApplication(
            @RequestParam String name,
            Authentication authentication) {

        Application application =
                applicationService.createApplication(
                        name,
                        authentication.getName()
                );

        return ResponseEntity.ok(convertToResponse(application));
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getApplications(
            Authentication authentication) {

        List<ApplicationResponse> applications =
                applicationService.getUserApplicationsByEmail(
                                authentication.getName()
                        ).stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(applications);
    }

    private ApplicationResponse convertToResponse(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getName(),
                application.getJarFileName(),
                application.getStatus(),
                application.getUploadedAt()
        );
    }
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApplicationResponse> uploadApplication(

            @RequestParam("name") String name,

            @RequestParam("file") MultipartFile file,

            Authentication authentication) throws IOException {

        Application application =
                applicationService.uploadApplication(
                        name,
                        authentication.getName(),
                        file
                );

        return ResponseEntity.ok(
                convertToResponse(application)
        );
    }
}
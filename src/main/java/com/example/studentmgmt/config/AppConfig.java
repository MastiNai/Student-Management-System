package com.example.studentmgmt.config;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = "com.example.studentmgmt")
@EntityScan("com.example.studentmgmt.model")
public class AppConfig {}

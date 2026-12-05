package com.example.student;

public record StudentRequest(
    String name,
    String email,
    String course
) {
}

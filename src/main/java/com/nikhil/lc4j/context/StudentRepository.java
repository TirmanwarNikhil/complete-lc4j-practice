package com.nikhil.lc4j.context;

public class StudentRepository
{
    public StudentProfile findStudent()
    {
        return new StudentProfile(
                "Dileep",
                "Advanced",
                "Java, Spring Boot, Docker",
                "Become an AI Engineer",
                120,
                "dileep@example.com",
                "123-456-7890"
        );
    }
}

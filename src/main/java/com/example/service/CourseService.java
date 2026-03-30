package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Course;
import com.example.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repository;

    // CREATE
    public Course addCourse(Course course) {
        return repository.save(course);
    }

    // READ ALL
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    // READ BY ID
    public Optional<Course> getCourseById(Long id) {
        return repository.findById(id);
    }

    // UPDATE
    public Course updateCourse(Long id, Course course) {
        Course existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existing.setTitle(course.getTitle());
        existing.setDuration(course.getDuration());
        existing.setFee(course.getFee());

        return repository.save(existing);
    }

    // DELETE
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }

    // SEARCH
    public List<Course> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}
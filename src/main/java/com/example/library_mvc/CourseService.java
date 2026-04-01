package com.example.library_mvc;

import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private Map<Integer, Course> courseMap = new HashMap<>();

    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    public Course getCourseById(int id) {
        return courseMap.get(id);
    }

    public Course addCourse(Course course) {
        courseMap.put(course.getCourseId(), course);
        return course;
    }

    public Course updateCourse(int id, Course course) {
        if(courseMap.containsKey(id)) {
            courseMap.put(id, course);
            return course;
        }
        return null;
    }

    public boolean deleteCourse(int id) {
        if(courseMap.containsKey(id)) {
            courseMap.remove(id);
            return true;
        }
        return false;
    }

    public List<Course> searchByTitle(String title){
        List<Course> result = new ArrayList<>();

        for(Course c : courseMap.values()){
            if(c.getTitle().equalsIgnoreCase(title)){
                result.add(c);
            }
        }
        return result;
    }
}
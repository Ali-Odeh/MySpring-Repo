package org.MySpring.Services;


import jakarta.transaction.Transactional;
import org.MySpring.Entities.Course;
import org.MySpring.Repositories.CourseRepository;
import org.MySpring.Exceptions.ResourceAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CourseService {

  private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

  @Autowired
  private CourseRepository courseRepository;

  public List<Course> getAllCourses(String topicId) {
    logger.info("Fetching all courses for topic ID: {}", topicId);
    List<Course> courses = new ArrayList<>();
    courseRepository.findByTopicId(topicId).forEach(courses::add);
    logger.info("Retrieved {} courses for topic ID: {}", courses.size(), topicId);
    return courses;
  }

  public Course getCourse(String id) {
    logger.info("Fetching course with ID: {}", id);
    return courseRepository.findById(id)
            .orElseThrow(() -> {
              logger.error("Course with ID {} not found", id);
              return new NoSuchElementException("Course with ID " + id + " not found");
            });
  }

   public void addCourse(Course course) {
    logger.info("Adding course with ID: {}", course.getId());
    if (courseRepository.existsById(course.getId())) {
      logger.error("Course with ID {} already exists", course.getId());
      throw new ResourceAlreadyExistsException("Course with ID " + course.getId() + " already exists");
    }
    courseRepository.save(course);
    logger.info("Course with ID {} added successfully", course.getId());
  }


   public void updateCourse(Course course) {
    logger.info("Updating course with ID: {}", course.getId());
    courseRepository.save(course);
    logger.info("Course with ID {} updated successfully", course.getId());
  }


   public void deleteCourse(String id) {
    logger.info("Deleting course with ID: {}", id);
    courseRepository.deleteById(id);
    logger.info("Course with ID {} deleted successfully", id);
  }
}
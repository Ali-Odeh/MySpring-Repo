package org.MySpring.Repositories;

import java.util.List;

import org.MySpring.Entities.Course;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, String> {
   public List<Course> findByTopicId(String topicId);
}

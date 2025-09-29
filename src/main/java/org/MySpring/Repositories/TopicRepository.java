package org.MySpring.Repositories;

import org.MySpring.Entities.Topic;
import org.springframework.data.repository.CrudRepository;

public interface TopicRepository extends CrudRepository<Topic, String> {

}

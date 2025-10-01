package org.MySpring.Services;


import org.MySpring.Entities.Topic;
import org.MySpring.Repositories.TopicRepository;
import org.MySpring.Exceptions.ResourceAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


@Service
public class TopicService {

  private static final Logger logger = LoggerFactory.getLogger(TopicService.class);

  @Autowired
  private TopicRepository topicRepository;

  public List<Topic> getAllTopics() {
    logger.info("Fetching all topics");
    List<Topic> topics = new ArrayList<>();
    topicRepository.findAll().forEach(topics::add);
    logger.info("Retrieved {} topics", topics.size());
    return topics;
  }

  public Topic getTopic(String id) {
    logger.info("Fetching topic with ID: {}", id);
    return topicRepository.findById(id)
            .orElseThrow(() -> {
              logger.error("Topic with ID {} not found", id);
              return new NoSuchElementException("Topic with ID " + id + " not found");
            });
  }

  public void addTopic(Topic topic) {
    logger.info("Adding topic with ID: {}", topic.getId());
    if (topicRepository.existsById(topic.getId())) {
      logger.error("Topic with ID {} already exists", topic.getId());
      throw new ResourceAlreadyExistsException("Topic with ID " + topic.getId() + " already exists");
    }
    topicRepository.save(topic);
    logger.info("Topic with ID {} added successfully", topic.getId());
  }

  public void updateTopic(String id, Topic topic) {
    logger.info("Updating topic with ID: {}", id);
    try {
      topicRepository.save(topic);
      logger.info("Topic with ID {} updated successfully", id);
    }
    catch (ObjectOptimisticLockingFailureException e) {
      logger.error("Optimistic locking failure for topic with ID: {}. Another user may have modified this topic.", id);
      throw new ObjectOptimisticLockingFailureException("Topic with ID " + id + " has been modified by another user. Please refresh and try again.", e);
    }
  }

  public void deleteTopic(String id) {
    logger.info("Deleting topic with ID: {}", id);
    topicRepository.deleteById(id);
    logger.info("Topic with ID {} deleted successfully", id);
  }
}
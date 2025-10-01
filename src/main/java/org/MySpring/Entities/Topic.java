package org.MySpring.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;



@Entity
public class Topic {


  @Id
  @NotNull(message = "ID cannot be null")
  @Size(min = 1, message = "ID must not be empty")
  private String id;

  @NotNull(message = "Name cannot be null")
  @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
  private String name;

  private String description;

  @Version
  private Long version;

  public Topic(){

  }

  public Topic (String id, String name, String description){
     super();
     this.id = id;
     this.name = name;
     this.description = description;
  }

  public String getId(){
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName(){
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription(){
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Long getVersion() {
    return version;
  }

  public void setVersion(Long version) {
    this.version = version;
  }

}

package dot.sv.core.shared.base.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
public abstract class BaseEntity {

  @Id
  @GeneratedValue
  public UUID id;

  @Column(nullable = false)
  public LocalDateTime createdAt;

  @Column(nullable = false)
  public LocalDateTime updatedAt;

  @Column(nullable = false)
  public Boolean isActive;

  @PrePersist
  protected void onCreate() {

    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
    isActive = true;
  }

  @PreUpdate
  protected void onUpdate() {

    updatedAt = LocalDateTime.now();
  }
}

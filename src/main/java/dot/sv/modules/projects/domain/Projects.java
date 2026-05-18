package dot.sv.modules.projects.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import dot.sv.core.emuns.ProjectStatus;
import dot.sv.core.shared.base.domain.BaseEntity;
import dot.sv.modules.stages.domain.Stages;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class Projects extends BaseEntity {
  @Column(nullable = false, length = 150)
  public String name;

  @Column(columnDefinition = "TEXT")
  public String description;

  @Column(nullable = false)
  public LocalDate startDate;

  @Column(nullable = false)
  public LocalDate endDate;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  public ProjectStatus status;

  @JsonIgnore
  @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  public List<Stages> stages = new ArrayList<>();
}
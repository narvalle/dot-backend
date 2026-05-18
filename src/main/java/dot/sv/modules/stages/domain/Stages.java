package dot.sv.modules.stages.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import dot.sv.core.emuns.StageStatus;
import dot.sv.core.shared.base.domain.BaseEntity;
import dot.sv.modules.projects.domain.Projects;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stages")
public class Stages extends BaseEntity {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "project_id", nullable = false)
  public Projects project;

  @Column(nullable = false, length = 150)
  public String name;

  @Column(nullable = false)
  public Integer orderSequence;

  @Column(nullable = false)
  public LocalDate startDate;

  @Column(nullable = false)
  public LocalDate estimatedEndDate;

  @Column(nullable = false, precision = 12, scale = 2)
  public BigDecimal estimatedBudget;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  public StageStatus status;
}
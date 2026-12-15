package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    @Query("SELECT DISTINCT p FROM Project p WHERE p.owner.developerId = :developerId")
    List<Project> findByDeveloperId(@Param("developerId") Long developerId);

    boolean existsByTitleIgnoreCaseAndOwnerDeveloperId(String title, Long developerId);
}

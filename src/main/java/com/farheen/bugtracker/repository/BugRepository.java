package com.farheen.bugtracker.repository;

import com.farheen.bugtracker.model.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BugRepository extends JpaRepository<Bug, Long> {
    List<Bug> findByStatus(String status);
    List<Bug> findBySeverity(String severity);
}

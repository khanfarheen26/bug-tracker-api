package com.farheen.bugtracker.service;

import com.farheen.bugtracker.model.Bug;
import com.farheen.bugtracker.repository.BugRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BugService {
    @Autowired
    private BugRepository repo;

    public Bug createBug(Bug bug) { return repo.save(bug); }
    public List<Bug> getAllBugs() { return repo.findAll(); }
    public Bug getBugById(Long id) { return repo.findById(id).orElseThrow(); }
    public List<Bug> getBugsByStatus(String status) { return repo.findByStatus(status); }
    public List<Bug> getBugsBySeverity(String severity) { return repo.findBySeverity(severity); }

    public Bug updateBug(Long id, Bug updated) {
        Bug bug = getBugById(id);
        bug.setStatus(updated.getStatus());
        bug.setAssignedTo(updated.getAssignedTo());
        bug.setSeverity(updated.getSeverity());
        bug.setDescription(updated.getDescription());
        return repo.save(bug);
    }

    public void deleteBug(Long id) { repo.deleteById(id); }
}

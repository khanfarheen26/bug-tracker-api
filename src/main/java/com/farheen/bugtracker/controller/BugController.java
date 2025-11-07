package com.farheen.bugtracker.controller;

import com.farheen.bugtracker.model.Bug;
import com.farheen.bugtracker.service.BugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bugs")
@CrossOrigin
public class BugController {

    @Autowired
    private BugService service;

    @PostMapping
    public Bug createBug(@RequestBody Bug bug) { return service.createBug(bug); }

    @GetMapping
    public List<Bug> getAllBugs() { return service.getAllBugs(); }

    @GetMapping("/{id}")
    public Bug getBugById(@PathVariable Long id) { return service.getBugById(id); }

    @PutMapping("/{id}")
    public Bug updateBug(@PathVariable Long id, @RequestBody Bug bug) { return service.updateBug(id, bug); }

    @DeleteMapping("/{id}")
    public void deleteBug(@PathVariable Long id) { service.deleteBug(id); }

    @GetMapping("/status/{status}")
    public List<Bug> getByStatus(@PathVariable String status) { return service.getBugsByStatus(status); }

    @GetMapping("/severity/{severity}")
    public List<Bug> getBySeverity(@PathVariable String severity) { return service.getBugsBySeverity(severity); }
}

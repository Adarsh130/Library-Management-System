package Library_Management_System.controller;


import Library_Management_System.entity.Issue;
import Library_Management_System.service.IssueServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    public IssueServices issueservices;

    //create a new issue

    @PostMapping
    public Issue addIssue(@RequestBody Issue issue){
        return issueservices.addIssue(issue);
    }

    //get all issues
    @GetMapping
    public List<Issue> getAllIssues(){
        return issueservices.getAllIssues();
    }

    //get issue by id
    @GetMapping("/{id}")
    public Issue getById(@PathVariable Long id){
        return issueservices.getById(id);
    }

    //update issue
    @PutMapping ("/{id}")
    public Issue updateIssue(@PathVariable Long id, @RequestBody Issue issue){
        return issueservices.updateIssue(id, issue);
    }

    //return the book and update the issue with return date
    @PutMapping("/rerun/{id}")
    public Issue returnBook(@PathVariable Long id, @RequestBody Issue issue){
        return issueservices.returnBook(id,issue);
    }

    //delete issue
    @DeleteMapping("/{id}")
    public String deleteIssue(@PathVariable Long id){
        issueservices.deleteissue(id);
        return "Issue deleted with id: " + id;
    }

}

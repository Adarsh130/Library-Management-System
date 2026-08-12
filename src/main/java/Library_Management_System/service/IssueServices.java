package Library_Management_System.service;


import Library_Management_System.entity.Issue;
import Library_Management_System.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueServices {

    @Autowired
    public IssueRepository issueRepository;

    public Issue addIssue(Issue issue) {
        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public Issue getById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Issue Not found with Id: "+id));
    }

    public Issue updateIssue(Long id, Issue issue) {

        Issue existing = getById(id);
        existing.setBook(issue.getBook());
        existing.setMember(issue.getMember());
        existing.setBook(issue.getBook());
        existing.setIssueDate(issue.getIssueDate());
        existing.setFine(issue.getFine());
        existing.setDueDate(issue.getDueDate());

        return issueRepository.save(existing);
    }

    public void deleteissue(Long id) {
        issueRepository.deleteById(id);
    }
}

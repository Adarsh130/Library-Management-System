package Library_Management_System.service;


import Library_Management_System.entity.Issue;
import Library_Management_System.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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

    public Issue returnBook(Long id, Issue issue) {
        Issue existing = getById(id);
        existing.setReturnDate(issue.getReturnDate());

        // Calculate fine if the book is returned after the due date
        if (existing.getReturnDate().isAfter(existing.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(existing.getDueDate(), existing.getReturnDate());
            double fineAmount = daysLate * 1.0; // Assuming $1 fine per day late
            existing.setFine(fineAmount);
        } else {
            existing.setFine(0.0);
        }

        return issueRepository.save(existing);
    }
}

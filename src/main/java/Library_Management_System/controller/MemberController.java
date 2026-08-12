package Library_Management_System.controller;


import Library_Management_System.entity.Member;
import Library_Management_System.service.MemberServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    public MemberServices memberServices;

    //create a new member
    @PostMapping
    public Member addMember(@RequestBody Member member){
        return memberServices.addmember(member);
    }

    //get all members
    @GetMapping
    public List<Member> getAllMembers(){
        return memberServices.getAllMembers();
    }

    //get by id
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id){
        return memberServices.getMemberById(id);
    }

    //update member details
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id, @RequestBody Member member){
        return memberServices.updateMember(id, member);
    }

    //delete member
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Long id){
        memberServices.deleteMemberById(id);
        return "Member deleted with id: " + id;
    }
}

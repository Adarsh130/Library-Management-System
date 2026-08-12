package Library_Management_System.service;

import Library_Management_System.entity.Member;
import Library_Management_System.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServices {

    @Autowired
    public MemberRepository memberrepository;


    public Member addmember(Member member) {
        return memberrepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberrepository.findAll();
    }

    public Member getMemberById(Long id) {
        return memberrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member Not Found with id "+ id));
    }

    public Member updateMember(Long id, Member member) {
        Member existing = getMemberById(id);
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        existing.setAddress(member.getAddress());
        existing.setPhone(member.getPhone());

        return memberrepository.save(existing);
    }

    public void deleteMemberById(Long id) {
        memberrepository.deleteById(id);
    }
}

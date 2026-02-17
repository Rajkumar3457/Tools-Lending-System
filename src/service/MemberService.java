package com.toolslending.service;

import com.toolslending.model.Member;
import com.toolslending.repository.MemberRepository;

import java.util.List;

public class MemberService {

    private MemberRepository repository = new MemberRepository();


    public void addMember(Member member) {

        if (member.getPhoneNumber() == null ||
                member.getPhoneNumber().length() != 10) {

            System.out.println("Phone number must be 10 digits!");
            return;
        }

        repository.addMember(member);
    }


    public List<Member> getAllMembers() {
        return repository.getAllMembers();
    }


    public Member getMemberById(int id) {
        return repository.getMemberById(id);
    }


    public void updateMember(Member member) {
        repository.updateMember(member);
    }


    public void deleteMember(int id) {
        repository.deleteMember(id);
    }
}

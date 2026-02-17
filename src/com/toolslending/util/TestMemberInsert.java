package com.toolslending;

import com.toolslending.model.Member;
import com.toolslending.repository.MemberRepository;

public class TestMemberInsert {

    public static void main(String[] args) {

        MemberRepository repository = new MemberRepository();

        Member member = new Member(
                "Rajkumar",
                "7892121291",
                "rajkumar@gmail.com",
                "mangalore"
        );

        repository.addMember(member);
    }
}

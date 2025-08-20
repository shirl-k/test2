package com.example.test2.service;

import com.example.test2.domain.member.Member;
import com.example.test2.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;  //@Autowired대신 생성자로 의존성 주입

    //회원가입
    @Transactional
    public Long join(Member member) {
        validateDuplicateMember(member);
        memberRepository.save(member);
        return member.getId();
    }
    //중복 동시가입 경우 예외처리
    private void validateDuplicateMember(Member member) {
        List<Member> findmembers = memberRepository.findByName(member.getName());
        if(!findmembers.isEmpty()) {
            throw new IllegalStateException("이미 존재하는 회원입니다.");
        }
    }
    //회원 단건 조회
    public Member findOne(Long memberId) {
        return memberRepository.findOne(memberId);
    }
    //회원 목록 조회
    public List<Member> findMembers() {
        return memberRepository.findAll();}
}

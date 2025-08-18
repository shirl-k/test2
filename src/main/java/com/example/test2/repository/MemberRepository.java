package com.example.test2.repository;

import com.example.test2.domain.memberentity.Member;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Repository
@AllArgsConstructor
public class MemberRepository {

    private final EntityManager em;

    public void save(Member member) { //Member타입의 member
        em.persist(member);
    }   //em.persist(member): member 집어넣으면 jpa가 영속성 컨텍스트에 member 객체 저장하는 로직
    //나중에 트랜잭션 커밋되는 시점에 db에 반영됨 db에 insert 쿼리 날아감

    public Member findOne(Long id) { //Long 타입의 id
        return em.find(Member.class, id);
    }

    public List<Member> findAll() {
        return em.createQuery("select m from Member m", Member.class).getResultList();
    }//jpql : sql과 문법이 거의 같은데 from의 대상이 테이블이 아닌 엔티티라는 점이 다름


    public List<Member> findByName(String name) { //m은 alias
        return em.createQuery("select m from Member m where m.name = :name", Member.class)
                .setParameter("name", name)
                .getResultList();
    }


}

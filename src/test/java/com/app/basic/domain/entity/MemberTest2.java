package com.app.basic.domain.entity;

import com.app.basic.domain.type.MemberGender;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Slf4j

// *JPA는 transactional 처리가 필수
@Transactional @Commit
class MemberTest2 {

    @Autowired
    EntityManagerFactory entityManagerFactory;

    @Test
    public void memberInsertTest() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try{
            Member member = new Member();
            member.setMemberName("홍길동");
            member.setMemberEmail("test123@gmail.com");
            member.setMemberPassword("1234");
            member.setMemberAge(22);
            member.setMemberGender(MemberGender.MALE);

            entityManager.persist(member);
            transaction.commit();
        }catch(Exception ex){
            transaction.rollback();
            throw new RuntimeException(ex);

    }
    }

}
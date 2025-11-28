package com.app.basic.domain.entity;

import com.app.basic.domain.type.ReplyStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
@Transactional
@Commit
class ReplyTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void replyInsertTest() {
        Reply reply = new Reply();
        reply.setReplyContent("Hello World");
        reply.setReplyWriter("정수");
        reply.setReplyStatus(ReplyStatus.PRIVATE);

        entityManager.persist(reply);
        entityManager.flush();
    }

    @Test
    public void replyUpdateTest() {
        Reply foundreply = new Reply();
    }
}
package com.app.basic.domain.entity;

import com.app.basic.domain.type.MemberGender;
import jakarta.persistence.*;
import lombok.*;

// buildChaining
@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TBL_MEMBER")
public class Member {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY) // mySql
//    @GeneratedValue(strategy = GenerationType.SEQUENCE) // Oracle
//    @GeneratedValue(strategy = GenerationType.AUTO) // Sequence로 자동증가
    @GeneratedValue // sequence로 자동증가
    private Long id;
    @Column(unique = true, nullable = false)
    private String memberEmail;
    @Column(name = "MEMBER_NAME")
    private String memberName;
    private String memberPassword;
    private Integer memberAge;

    @Enumerated(EnumType.STRING)
    private MemberGender memberGender;
}

package com.app.basic.domain.entity;

import com.app.basic.domain.type.MemberGender;
import com.app.basic.domain.type.ProductStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

// buildChaining
@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TBL_PRODUCT")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String productName;
    @ColumnDefault("자사몰")
    private String productBrand;
    @ColumnDefault("0")
    private Integer productPrice;
    private LocalDateTime productReleaseDate;
    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus;

    {
        this.productReleaseDate = LocalDateTime.now();
    }

}

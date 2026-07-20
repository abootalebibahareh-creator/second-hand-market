package com.secondhand.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Entity
public class SellerRating {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private Integer score;

    @Getter
    @Setter
    private String comment;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "buyer_id")
    private User buyer;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Getter
    @Setter
    private LocalDateTime createAt;

    //getter and setter method


}

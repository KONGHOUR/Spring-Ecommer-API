package co.istadhour.a01m1springwebmvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
// Make class to be JPA Entity
@Entity
@Table(name = "product")

public class Product {
    @Id
    private String code;

    @Column(length =  150, nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal price;


    private String picture;

    @Column(nullable = false)
    private Boolean isAvailable;

    @ManyToOne
    private Category category;
}

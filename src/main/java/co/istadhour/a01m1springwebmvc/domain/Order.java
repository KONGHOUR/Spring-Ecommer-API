package co.istadhour.a01m1springwebmvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;



@Getter
@Setter
@NoArgsConstructor
// Make class to be JPA Entity
@Entity
@Table(name = "order")

public class Order {
    @Id
    @GeneratedValue
    private UUID id;
    @Column(nullable = false)
    private Instant orderedAt;
    @Column(nullable = false)
    private String orderedBy;

    @OneToMany(mappedBy = "order")
    private List<Order_Line> orderlineList;
}

package AloTra.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Shipping_Carriers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShippingCarrier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "base_fee", nullable = false, columnDefinition = "DECIMAL(18,2) DEFAULT 0")
    private Double baseFee;

    @Column(name = "is_active", columnDefinition = "BIT DEFAULT 1")
    private Boolean isActive;
}
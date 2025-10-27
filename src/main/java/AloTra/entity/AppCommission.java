package AloTra.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "App_Commissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppCommission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false, unique = true)
    private Category category;

    @Column(name = "commission_rate", nullable = false)
    private Double commissionRate;

    @ManyToOne
    @JoinColumn(name = "last_updated_by_admin_id", nullable = false)
    private Account admin;
}
package AloTra.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Vouchers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "discount_type", nullable = false, length = 20)
    private String discountType;

    @Column(name = "discount_value", nullable = false)
    private Double discountValue;

    @Column(name = "max_discount_amount")
    private Double maxDiscountAmount;

    @Column(name = "min_order_value", columnDefinition = "DECIMAL(18,2) DEFAULT 0")
    private Double minOrderValue;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "used_count", columnDefinition = "INT DEFAULT 0")
    private Integer usedCount;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDateTime endDate;

    @Column(name = "created_by_role", length = 20)
    private String createdByRole;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shopId;
}
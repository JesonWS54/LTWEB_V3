package AloTra.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Account account;

    @ManyToOne
    @JoinColumn(name = "shop_id", nullable = false)
    private Shop shopId;

    @Column(name = "shipping_address", nullable = false, length = 500)
    private String shippingAddress;

    @Column(name = "shipping_phone", nullable = false, length = 15)
    private String shippingPhone;

    @Column(name = "shipping_full_name", nullable = false, length = 100)
    private String shippingFullName;

    @ManyToOne
    @JoinColumn(name = "shipping_carrier_id")
    private ShippingCarrier shippingCarrier;

    @Column(name = "shipping_fee", columnDefinition = "DECIMAL(18,2) DEFAULT 0")
    private Double shippingFee;

    @Column(name = "items_total_price", nullable = false)
    private Double itemsTotalPrice;

    @Column(name = "voucher_discount", columnDefinition = "DECIMAL(18,2) DEFAULT 0")
    private Double voucherDiscount;

    @Column(name = "commission_fee", columnDefinition = "DECIMAL(18,2) DEFAULT 0")
    private Double commissionFee;

    @Column(name = "final_total", nullable = false)
    private Double finalTotal;

    @Column(name = "status", nullable = false, length = 30, columnDefinition = "NVARCHAR(30) DEFAULT 'PENDING'")
    private String status;

    @Column(name = "payment_method", nullable = false, length = 20)
    private String paymentMethod;

    @Column(name = "payment_status", nullable = false, length = 20, columnDefinition = "NVARCHAR(20) DEFAULT 'UNPAID'")
    private String paymentStatus;

    @Column(name = "notes", length = 500)
    private String notes;

    @ManyToOne
    @JoinColumn(name = "shipper_id")
    private Account shipper;

    @Column(name = "created_at", columnDefinition = "DATETIME DEFAULT GETDATE()")
    private LocalDateTime createdAt;

    @Column(name = "updated_at", columnDefinition = "DATETIME DEFAULT GETDATE()")
    private LocalDateTime updatedAt;
}
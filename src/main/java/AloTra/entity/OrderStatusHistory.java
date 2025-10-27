package AloTra.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Order_Status_History")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @ManyToOne
    @JoinColumn(name = "changed_by_user_id")
    private Account changedBy;

    @Column(name = "timestamp", columnDefinition = "DATETIME DEFAULT GETDATE()")
    private LocalDateTime timestamp;

    @Column(name = "notes", length = 255)
    private String notes;
}
package AloTra.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Wishlist") // Ánh xạ vào bảng Wishlist
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductFavorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Account account; // Liên kết với bảng Users (thông qua entity Account)

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product; // Liên kết với bảng Products

    // SỬA LỖI Ở ĐÂY:
    // Đổi @Column name từ "created_at" thành "added_at" để khớp CSDL
    // Đổi tên trường từ createdAt thành addedAt cho nhất quán
    @Column(name = "added_at", columnDefinition = "DATETIME DEFAULT GETDATE()")
    private LocalDateTime addedAt;
}

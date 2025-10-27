package AloTra.Model;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private Long shopId;
    private String shopName;
    private Long categoryId;
    private String categoryName;
    private String name;
    private String description;
    private Double basePrice;
    private Integer stockQuantity;
    private Integer soldCount;
    private Double rating;
    private Integer reviewCount;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
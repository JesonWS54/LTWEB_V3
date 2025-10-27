package AloTra.Model;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {
    private Long id;
    private Long cartId;
    private Long productId;
    private String productName;
    private String productThumbnail;
    private Integer quantity;
    private Double priceAtAdd;
    private LocalDateTime addedAt;
}
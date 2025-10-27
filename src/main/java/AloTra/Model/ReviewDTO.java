package AloTra.Model;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    private Long id;
    private Long accountId;
    private String accountUsername;
    private Long productId;
    private String productName;
    private Long orderItemId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
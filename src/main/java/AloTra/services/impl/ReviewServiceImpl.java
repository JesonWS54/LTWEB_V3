package AloTra.services.impl;

import AloTra.Model.ReviewDTO;
import AloTra.entity.Review;
import AloTra.repository.ReviewRepository;
import AloTra.services.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Override
    public Page<ReviewDTO> getReviewsByProduct(Long productId, Pageable pageable) {
        Page<Review> reviewPage = reviewRepository.findByProduct_IdOrderByCreatedAtDesc(productId, pageable);
        return reviewPage.map(this::convertToDTO); // Chuyển đổi sang DTO
    }

    // Hàm chuyển đổi Review sang ReviewDTO (cần có ReviewDTO.java)
    private ReviewDTO convertToDTO(Review review) {
        if (review == null) return null;
        ReviewDTO dto = new ReviewDTO();
        dto.setId(review.getId());
        dto.setAccountId(review.getAccount() != null ? review.getAccount().getId() : null);
        dto.setAccountUsername(review.getAccount() != null ? review.getAccount().getUsername() : "Ẩn danh"); // Hoặc tên user
        dto.setProductId(review.getProduct() != null ? review.getProduct().getId() : null);
        dto.setProductName(review.getProduct() != null ? review.getProduct().getName() : "Sản phẩm không tồn tại");
        // dto.setOrderItemId(review.getOrderItem() != null ? review.getOrderItem().getId() : null); // Cần OrderItem
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setCreatedAt(review.getCreatedAt());
        // Thêm logic lấy media nếu cần
        return dto;
    }

    // TODO: Triển khai các hàm addReview, hasUserPurchasedProduct sau khi có Order/OrderItem
}

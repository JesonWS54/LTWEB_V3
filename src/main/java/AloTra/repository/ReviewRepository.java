package AloTra.repository;

import AloTra.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Lấy tất cả đánh giá cho một sản phẩm (phân trang)
    Page<Review> findByProduct_IdOrderByCreatedAtDesc(Long productId, Pageable pageable);

    // Lấy tất cả đánh giá cho một sản phẩm (không phân trang, có thể dùng để tính rating trung bình)
    List<Review> findByProduct_Id(Long productId);

    // (Sau này cần thêm) Kiểm tra xem user đã review cho order item cụ thể chưa
    // boolean existsByAccount_IdAndOrderItem_Id(Long accountId, Long orderItemId);

}

package AloTra.services;

import AloTra.Model.ProductDTO; // Sử dụng ProductDTO
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    /**
     * Lấy các sản phẩm bán chạy nhất (> 10 sold) cho trang chủ User.
     * @param pageable Phải chứa Sort theo soldCount desc và giới hạn số lượng.
     * @return Page chứa ProductDTO.
     */
    Page<ProductDTO> getTopSellingProductsForHome(Pageable pageable);

    /**
     * Lấy Top 10 sản phẩm bán chạy nhất cho trang Menu.
     * @param pageable Chỉ cần PageRequest.of(0, 10).
     * @return Page chứa ProductDTO.
     */
    Page<ProductDTO> getTop10BestSellingForMenu(Pageable pageable);


    /**
     * Lấy tất cả sản phẩm đang active cho trang Menu, có lọc category và phân trang/sắp xếp.
     * Dùng cho các sort: rating, review_count, createdAt.
     * @param categoryId ID của category cần lọc (null nếu lấy tất cả).
     * @param pageable Chứa thông tin phân trang và Sắp xếp.
     * @return Page chứa ProductDTO.
     */
    Page<ProductDTO> getAllActiveProductsForMenu(Long categoryId, Pageable pageable);

}
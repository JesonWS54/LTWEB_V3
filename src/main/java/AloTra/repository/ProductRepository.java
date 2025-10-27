package AloTra.repository;

import AloTra.Model.ProductDTO; // Sử dụng ProductDTO
import AloTra.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Lấy các sản phẩm bán chạy cho Trang chủ User (> threshold sold).
     * Sắp xếp theo soldCount giảm dần. Giới hạn bởi Pageable.
     * @param threshold Số lượng bán tối thiểu (vd: 10)
     * @param pageable Chứa thông tin phân trang và Sort (theo soldCount desc)
     * @return Page chứa ProductDTO.
     */
    @Query("SELECT new AloTra.Model.ProductDTO(" +
           "p.id, p.shop.id, p.shop.shopName, p.category.id, p.category.name, p.name, p.description, " +
           "p.basePrice, p.stockQuantity, p.soldCount, p.rating, p.reviewCount, p.status, p.createdAt, p.updatedAt) " +
           "FROM Product p JOIN p.shop JOIN p.category " +
           "WHERE p.status = 'ACTIVE' AND p.soldCount > :threshold ")
           // ORDER BY được xử lý bởi Pageable
    Page<ProductDTO> findTopSellingForHome(@Param("threshold") int threshold, Pageable pageable);

     /**
     * Lấy Top 10 sản phẩm bán chạy nhất cho Sidebar/Trang Menu.
     * @param pageable Phải là PageRequest.of(0, 10). Sort không cần thiết nếu query có ORDER BY.
     * @return Page chứa ProductDTO.
     */
    @Query("SELECT new AloTra.Model.ProductDTO(" +
           "p.id, p.shop.id, p.shop.shopName, p.category.id, p.category.name, p.name, p.description, " +
           "p.basePrice, p.stockQuantity, p.soldCount, p.rating, p.reviewCount, p.status, p.createdAt, p.updatedAt) " +
           "FROM Product p JOIN p.shop JOIN p.category " +
           "WHERE p.status = 'ACTIVE' AND p.soldCount > 0 " + // Chỉ lấy SP đã bán được
           "ORDER BY p.soldCount DESC, p.id ASC") // Sắp xếp trong query
    Page<ProductDTO> findTop10BestSellingForMenu(Pageable pageable); // Pageable chỉ dùng để giới hạn limit = 10

    /**
     * Lấy TẤT CẢ sản phẩm đang ACTIVE cho trang Menu User, có lọc theo category.
     * Dùng cho các kiểu sắp xếp: rating, review_count, createdAt.
     * Sắp xếp và phân trang bởi Pageable.
     * @param categoryId ID của category cần lọc (null nếu lấy tất cả)
     * @param pageable Chứa thông tin phân trang và Sắp xếp (theo rating, review_count, createdAt)
     * @return Page chứa ProductDTO.
     */
    @Query("SELECT new AloTra.Model.ProductDTO(" +
           "p.id, p.shop.id, p.shop.shopName, p.category.id, p.category.name, p.name, p.description, " +
           "p.basePrice, p.stockQuantity, p.soldCount, p.rating, p.reviewCount, p.status, p.createdAt, p.updatedAt) " +
           "FROM Product p JOIN p.shop JOIN p.category " +
           "WHERE p.status = 'ACTIVE' AND (:categoryId IS NULL OR p.category.id = :categoryId)")
           // ORDER BY được xử lý bởi Pageable
    Page<ProductDTO> findAllActiveProductsForMenu(@Param("categoryId") Long categoryId, Pageable pageable);

}
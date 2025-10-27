package AloTra.repository;

import AloTra.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository cho Category.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // Tự động tìm tất cả Category đang active
    List<Category> findByIsActiveTrue();
}

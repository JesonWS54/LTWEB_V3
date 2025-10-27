package AloTra.services;

import AloTra.entity.Category;
import java.util.List;

/**
 * Interface cho logic nghiệp vụ liên quan đến Category.
 */
public interface CategoryService {

    /**
     * Lấy tất cả danh mục đang hoạt động (active)
     * @return List<Category>
     */
    List<Category> getActiveCategories();
}

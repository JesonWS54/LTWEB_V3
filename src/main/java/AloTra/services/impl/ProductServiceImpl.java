package AloTra.services.impl;

import AloTra.Model.ProductDTO; // Sử dụng ProductDTO
import AloTra.repository.ProductRepository;
import AloTra.services.ProductService; // Import interface
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    private static final int HOME_BEST_SELLER_THRESHOLD = 10; // Ngưỡng bán chạy cho Home

    @Override
    public Page<ProductDTO> getTopSellingProductsForHome(Pageable pageable) {
        // Pageable phải được tạo ở Controller với Sort.by("soldCount").descending()
        return productRepository.findTopSellingForHome(HOME_BEST_SELLER_THRESHOLD, pageable);
    }

    @Override
    public Page<ProductDTO> getTop10BestSellingForMenu(Pageable pageable) {
        // Pageable chỉ cần giới hạn 10 sản phẩm, sort đã có trong query
        return productRepository.findTop10BestSellingForMenu(pageable);
    }


    @Override
    public Page<ProductDTO> getAllActiveProductsForMenu(Long categoryId, Pageable pageable) {
        // Pageable được tạo ở Controller với sort theo yêu cầu (rating, reviewCount, createdAt)
        return productRepository.findAllActiveProductsForMenu(categoryId, pageable);
    }
}


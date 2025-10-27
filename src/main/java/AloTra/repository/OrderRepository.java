package AloTra.repository;

import AloTra.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Phương thức tìm đơn hàng của user theo ID, có phân trang
    Page<Order> findByAccount_Id(Long userId, Pageable pageable);

    // Phương thức tìm đơn hàng của user theo ID và trạng thái, có phân trang
    Page<Order> findByAccount_IdAndStatus(Long userId, String status, Pageable pageable);

    // Có thể thêm các phương thức query khác nếu cần
}
 

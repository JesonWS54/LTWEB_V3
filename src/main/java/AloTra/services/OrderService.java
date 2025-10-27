package AloTra.services;

import AloTra.Model.OrderDTO; // Giả định OrderDTO đã tồn tại
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    /**
     * Lấy danh sách đơn hàng của user (phân trang).
     * @param userId ID của user.
     * @param status Trạng thái cần lọc (null nếu lấy tất cả).
     * @param pageable Thông tin phân trang.
     * @return Trang đơn hàng (Page<OrderDTO>).
     */
    Page<OrderDTO> findUserOrders(Long userId, String status, Pageable pageable);

    // TODO: Thêm các hàm khác (vd: getOrderDetails(orderId, userId))
}
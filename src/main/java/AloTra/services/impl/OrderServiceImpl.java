package AloTra.services.impl;

import AloTra.Model.OrderDTO;
import AloTra.entity.Order;
import AloTra.repository.OrderRepository;
import AloTra.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList; // Import ArrayList nếu OrderItemDTO được dùng

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Page<OrderDTO> findUserOrders(Long userId, String status, Pageable pageable) {
        Page<Order> orderPage;
        if (status != null && !status.isEmpty() && !"ALL".equalsIgnoreCase(status)) {
            // Sử dụng tên trường đúng trong Repository method
            orderPage = orderRepository.findByAccount_IdAndStatus(userId, status, pageable);
        } else {
             // Sử dụng tên trường đúng trong Repository method
            orderPage = orderRepository.findByAccount_Id(userId, pageable);
        }
        // Chuyển đổi Page<Order> sang Page<OrderDTO>
        return orderPage.map(this::convertToDTO);
    }

    // Hàm chuyển đổi - Cần đảm bảo Order entity có các getter tương ứng
    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());

        // Gọi đúng getter getAccount()
        if (order.getAccount() != null) {
            dto.setAccountId(order.getAccount().getId());
            dto.setAccountUsername(order.getAccount().getUsername()); // Giả định Account có getUsername()
        }

        // *** SỬA LỖI Ở ĐÂY: Gọi đúng getter getShopId() ***
        if (order.getShopId() != null) {
            dto.setShopId(order.getShopId().getId()); // Sửa thành getShopId()
            dto.setShopName(order.getShopId().getShopName()); // Sửa thành getShopId()
        }

        dto.setShippingAddress(order.getShippingAddress());
        dto.setShippingPhone(order.getShippingPhone());
        dto.setShippingFullName(order.getShippingFullName());

        // Gọi đúng getter getShippingCarrier()
        if (order.getShippingCarrier() != null) {
             dto.setShippingCarrierId(order.getShippingCarrier().getId());
             // dto.setShippingCarrierName(order.getShippingCarrier().getName()); // Cần có entity ShippingCarrier và getName()
        }
        dto.setShippingFee(order.getShippingFee());

        dto.setItemsTotalPrice(order.getItemsTotalPrice());
        dto.setVoucherDiscount(order.getVoucherDiscount());
        dto.setCommissionFee(order.getCommissionFee());
        dto.setFinalTotal(order.getFinalTotal());

        dto.setStatus(order.getStatus());
        dto.setPaymentMethod(order.getPaymentMethod());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setNotes(order.getNotes());

        // Gọi đúng getter getShipper()
        if (order.getShipper() != null) {
            dto.setShipperId(order.getShipper().getId());
           // dto.setShipperUsername(order.getShipper().getUsername()); // Giả định Shipper (Account) có getUsername()
        }

        // Chuyển đổi OrderItem sang OrderItemDTO (cần có OrderItemDTO và logic)
        // if (order.getOrderItems() != null) {
        //     dto.setItems(order.getOrderItems().stream()
        //         .map(this::convertItemToDTO) // Cần hàm convertItemToDTO
        //         .collect(Collectors.toList()));
        // } else {
        //     dto.setItems(new ArrayList<>());
        // }
        dto.setItems(new ArrayList<>()); // Tạm thời để list rỗng


        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());

        return dto;
    }

     // TODO: Implement các hàm khác của OrderService nếu có
     // TODO: Implement hàm convertItemToDTO nếu cần
}
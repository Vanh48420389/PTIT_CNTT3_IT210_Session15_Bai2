package org.example.it210_session15_bai2.service;

import org.example.it210_session15_bai2.model.entity.Order;
import org.example.it210_session15_bai2.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;


    @Transactional
    public void emergencyCancelOrder(Long orderId) {
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Mã đơn hàng không hợp lệ (phải là số nguyên dương).");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng mã #" + orderId + " trong hệ thống!"));

        if ("DELIVERED".equals(order.getStatus())) {
            throw new IllegalStateException("Đơn hàng #" + orderId + " đã giao thành công. Từ chối hủy!");
        }

        if ("CANCELLED".equals(order.getStatus())) {
            throw new IllegalStateException("Đơn hàng #" + orderId + " vốn đã bị hủy từ trước.");
        }

        int updatedRows = orderRepository.cancelFraudulentOrder(orderId);

        if (updatedRows == 0) {
            throw new RuntimeException("Lỗi hệ thống: Hủy đơn hàng thất bại do không có bản ghi nào được tác động!");
        }
    }
}
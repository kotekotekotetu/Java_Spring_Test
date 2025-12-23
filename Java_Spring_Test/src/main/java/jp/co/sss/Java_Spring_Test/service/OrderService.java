package jp.co.sss.Java_Spring_Test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.Java_Spring_Test.entity.Cart;
import jp.co.sss.Java_Spring_Test.entity.Order;
import jp.co.sss.Java_Spring_Test.entity.OrderItem;
import jp.co.sss.Java_Spring_Test.entity.User;
import jp.co.sss.Java_Spring_Test.repository.CartRepository;
import jp.co.sss.Java_Spring_Test.repository.OrderItemRepository;
import jp.co.sss.Java_Spring_Test.repository.OrderRepository;
import jp.co.sss.Java_Spring_Test.repository.UserRepository;

/**
 * 注文サービス
 */
@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        CartRepository cartRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    /**
     * 注文確定処理
     * @param userId ユーザーID
     * @param cartList カートリスト
     * @param totalAmount 合計金額
     * @throws IllegalArgumentException ユーザーが存在しない場合
     */
    public void completeOrder(Integer userId, List<Cart> cartList, int totalAmount) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("ユーザーが存在しません"));

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus("購入完了");
        order = orderRepository.save(order);

        for (Cart cart : cartList) {
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(cart.getProduct());
            item.setQuantity(cart.getQuantity());
            item.setPrice(cart.getProduct().getIncludeTax());
            orderItemRepository.save(item);
        }

        cartRepository.deleteAll(cartList);
    }

    /**
     * 注文履歴取得
     * @param userId ユーザーID
     * @return 注文リスト（新しい順）
     */
    public List<Order> findOrderHistory(Integer userId) {
        return orderRepository.findByUser_UserIdOrderByCreatedAtDesc(userId);
    }
}

package jp.co.sss.Java_Spring_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.OrderItem;

/**
 * 注文商品リポジトリ
 */
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

    /**
     * 注文IDで注文商品一覧を取得
     * @param orderId 注文ID
     * @return 注文商品リスト
     */
    List<OrderItem> findByOrder_OrderId(Integer orderId);
}

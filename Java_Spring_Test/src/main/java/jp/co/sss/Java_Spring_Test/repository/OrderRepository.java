package jp.co.sss.Java_Spring_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Order;

/**
 * 注文リポジトリ
 */
public interface OrderRepository extends JpaRepository<Order, Integer> {

    /**
     * ユーザーIDで注文一覧取得（作成日時の降順）
     * @param userId ユーザーID
     * @return 注文リスト（新しい順）
     */
    List<Order> findByUser_UserIdOrderByCreatedAtDesc(Integer userId);
}

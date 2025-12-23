package jp.co.sss.Java_Spring_Test.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Cart;

/**
 * カートリポジトリ
 */
public interface CartRepository extends JpaRepository<Cart, Integer> {

    /**
     * ユーザー単位のカート一覧取得
     * @param userId ユーザーID
     * @return カートリスト
     */
    List<Cart> findByUser_UserId(Integer userId);

    /**
     * 同一ユーザー×同一商品のカート取得
     * @param userId ユーザーID
     * @param productId 商品ID
     * @return カート情報（存在しない場合は空のOptional）
     */
    Optional<Cart> findByUser_UserIdAndProduct_ProductId(
            Integer userId,
            Integer productId
    );
}

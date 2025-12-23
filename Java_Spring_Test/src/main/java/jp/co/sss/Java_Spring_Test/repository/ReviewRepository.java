package jp.co.sss.Java_Spring_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Review;

/**
 * レビューリポジトリ
 */
public interface ReviewRepository extends JpaRepository<Review, Integer> {

    /**
     * 商品IDでレビュー一覧を取得
     * @param productId 商品ID
     * @return レビューリスト
     */
    List<Review> findByProduct_ProductId(Integer productId);
}

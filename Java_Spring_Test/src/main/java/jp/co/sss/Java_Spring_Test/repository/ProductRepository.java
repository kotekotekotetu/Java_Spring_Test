package jp.co.sss.Java_Spring_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Product;

/**
 * 商品リポジトリ
 */
public interface ProductRepository extends JpaRepository<Product, Integer> {

    /**
     * 商品名で部分一致検索
     * @param keyword 検索キーワード
     * @return 商品リスト
     */
    List<Product> findByProductNameContaining(String keyword);

    /**
     * カテゴリーIDで検索
     * @param categoryId カテゴリーID
     * @return 商品リスト
     */
    List<Product> findByCategory_CategoryId(Integer categoryId);

    /**
     * 商品名×カテゴリーの複合検索
     * @param keyword 検索キーワード
     * @param categoryId カテゴリーID
     * @return 商品リスト
     */
    List<Product> findByProductNameContainingAndCategory_CategoryId(
            String keyword,
            Integer categoryId
    );

    /**
     * 最新商品5件を取得
     * @return 商品リスト（作成日時の降順で5件）
     */
    List<Product> findTop5ByOrderByCreatedAtDesc();
}

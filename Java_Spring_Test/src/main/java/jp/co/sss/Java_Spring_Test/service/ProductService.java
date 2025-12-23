package jp.co.sss.Java_Spring_Test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.Java_Spring_Test.entity.Product;
import jp.co.sss.Java_Spring_Test.repository.ProductRepository;

/**
 * 商品サービス
 */
@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * 全商品取得
     * @return 商品リスト
     */
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    /**
     * 商品検索
     * @param keyword 検索キーワード
     * @param categoryId カテゴリーID
     * @return 検索結果の商品リスト
     */
    public List<Product> search(String keyword, Integer categoryId) {
        boolean hasKeyword = keyword != null && !keyword.isBlank();
        boolean hasCategory = categoryId != null;

        if (hasKeyword && hasCategory) {
            return productRepository
                    .findByProductNameContainingAndCategory_CategoryId(
                            keyword, categoryId
                    );
        }

        if (hasKeyword) {
            return productRepository.findByProductNameContaining(keyword);
        }

        if (hasCategory) {
            return productRepository.findByCategory_CategoryId(categoryId);
        }

        return productRepository.findAll();
    }

    /**
     * 商品詳細取得
     * @param productId 商品ID
     * @return 商品情報
     * @throws IllegalArgumentException 商品が存在しない場合
     */
    public Product findById(Integer productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("商品が存在しません"));
    }

    /**
     * TOP画面用の最新商品取得
     * @return 最新商品リスト（5件）
     */
    public List<Product> findTopProducts() {
        return productRepository.findTop5ByOrderByCreatedAtDesc();
    }

    /**
     * 在庫減少処理
     * @param productId 商品ID
     * @param quantity 減少数量
     * @throws IllegalArgumentException 商品が存在しない場合
     * @throws IllegalStateException 在庫不足の場合
     */
    @Transactional
    public void decreaseStock(Integer productId, int quantity) {
        Product product = findById(productId);
        if (product.getStock() < quantity) {
            throw new IllegalStateException("在庫が不足しています");
        }
        product.setStock(product.getStock() - quantity);
    }
}

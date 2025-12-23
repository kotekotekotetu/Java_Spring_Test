package jp.co.sss.Java_Spring_Test.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.co.sss.Java_Spring_Test.entity.SaleItem;

/**
 * セール商品リポジトリ
 */
@Repository
public interface SaleItemRepository extends JpaRepository<SaleItem, Integer> {

    /**
     * 現在日時がセール期間内の商品を取得
     * @param start 現在日時（開始日時との比較用）
     * @param end 現在日時（終了日時との比較用）
     * @return セール期間内の商品リスト
     */
    List<SaleItem> findByStartMonthLessThanEqualAndEndMonthGreaterThanEqual(
            LocalDateTime start,
            LocalDateTime end
    );
}

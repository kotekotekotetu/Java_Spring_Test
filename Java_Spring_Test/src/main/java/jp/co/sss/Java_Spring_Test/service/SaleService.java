package jp.co.sss.Java_Spring_Test.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jp.co.sss.Java_Spring_Test.entity.SaleItem;
import jp.co.sss.Java_Spring_Test.repository.SaleItemRepository;

/**
 * セールサービス
 */
@Service
public class SaleService {

    private final SaleItemRepository saleItemRepository;

    public SaleService(SaleItemRepository saleItemRepository) {
        this.saleItemRepository = saleItemRepository;
    }

    /**
     * 現在のセール商品をカテゴリー別に取得
     * @return カテゴリー名をキーとしたセール商品のマップ
     */
    public Map<String, List<SaleItem>> getSaleItemsGroupedByCategory() {
        LocalDateTime now = LocalDateTime.now();
        List<SaleItem> saleItems =
                saleItemRepository
                    .findByStartMonthLessThanEqualAndEndMonthGreaterThanEqual(now, now);

        return saleItems.stream()
                .collect(Collectors.groupingBy(
                        saleItem ->
                            saleItem.getProduct()
                                    .getCategory()
                                    .getCategoryName()
                ));
    }
}

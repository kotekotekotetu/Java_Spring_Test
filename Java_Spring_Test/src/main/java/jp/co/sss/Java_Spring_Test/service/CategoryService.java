package jp.co.sss.Java_Spring_Test.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.sss.Java_Spring_Test.entity.Category;
import jp.co.sss.Java_Spring_Test.repository.CategoryRepository;

/**
 * カテゴリーサービス
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * 全カテゴリー取得
     * @return カテゴリーリスト
     */
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    /**
     * カテゴリーIDで検索
     * @param categoryId カテゴリーID
     * @return カテゴリー情報（見つからない場合はnull）
     */
    public Category findById(Integer categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }
}

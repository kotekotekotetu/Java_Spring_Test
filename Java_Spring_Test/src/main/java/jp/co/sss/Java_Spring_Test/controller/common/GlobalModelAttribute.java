package jp.co.sss.Java_Spring_Test.controller.common;

import java.util.List;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jp.co.sss.Java_Spring_Test.entity.Category;
import jp.co.sss.Java_Spring_Test.service.CategoryService;

/**
 * 全コントローラー共通のモデル属性設定クラス
 */
@ControllerAdvice
public class GlobalModelAttribute {

    private final CategoryService categoryService;

    public GlobalModelAttribute(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * 全画面共通のカテゴリー一覧を設定
     * @return カテゴリーリスト
     */
    @ModelAttribute("categoryList")
    public List<Category> setCategoryList() {
        return categoryService.findAll();
    }
}

package jp.co.sss.Java_Spring_Test.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.Java_Spring_Test.entity.Category;
import jp.co.sss.Java_Spring_Test.entity.Product;
import jp.co.sss.Java_Spring_Test.entity.Review;
import jp.co.sss.Java_Spring_Test.service.CategoryService;
import jp.co.sss.Java_Spring_Test.service.ProductService;
import jp.co.sss.Java_Spring_Test.service.ReviewService;

@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final ReviewService reviewService;
    private final CategoryService categoryService;

    public ProductController(ProductService productService,
                             ReviewService reviewService,
                             CategoryService categoryService) {
        this.productService = productService;
        this.reviewService = reviewService;
        this.categoryService = categoryService;
    }

    /**
     * 商品詳細
     * @param productId 商品ID
     * @param model ビューに渡すデータを格納するモデル
     * @return 商品詳細画面
     */
    @GetMapping("/{productId}")
    public String productDetail(@PathVariable Integer productId, Model model) {
        Product product = productService.findById(productId);
        List<Review> reviewList = reviewService.findByProductId(productId);

        model.addAttribute("product", product);
        model.addAttribute("reviewList", reviewList);
        model.addAttribute("content", "product/detail");
        model.addAttribute("title", "商品詳細");

        return "common/layout";
    }

    /**
     * 商品一覧・検索
     * @param keyword 検索キーワード
     * @param categoryId カテゴリーID
     * @param model ビューに渡すデータを格納するモデル
     * @return 商品一覧画面
     */
    @GetMapping("/list")
    public String productList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            Model model) {

        List<Product> productList = productService.search(keyword, categoryId);

        String selectedCategoryName = null;
        if (categoryId != null) {
            Category category = categoryService.findById(categoryId);
            if (category != null) {
                selectedCategoryName = category.getCategoryName();
            }
        }

        model.addAttribute("productList", productList);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("selectedCategoryName", selectedCategoryName);
        model.addAttribute("content", "product/list");
        model.addAttribute("title", "商品一覧");

        return "common/layout";
    }
}

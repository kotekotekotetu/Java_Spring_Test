package jp.co.sss.Java_Spring_Test.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jp.co.sss.Java_Spring_Test.service.ProductService;
import jp.co.sss.Java_Spring_Test.service.ReviewService;

@Controller
public class ReviewController {

    private final ReviewService reviewService;
    private final ProductService productService;

    public ReviewController(ReviewService reviewService,
                            ProductService productService) {
        this.reviewService = reviewService;
        this.productService = productService;
    }

    /**
     * 口コミ投稿画面表示
     * @param productId 商品ID
     * @param model ビューに渡すデータを格納するモデル
     * @return 口コミ投稿画面
     */
    @GetMapping("/review/{productId}")
    public String reviewForm(@PathVariable Integer productId,
                             Model model) {

        model.addAttribute("product",
                productService.findById(productId));
        model.addAttribute("content", "review/form");
        model.addAttribute("title", "口コミ投稿画面");

        return "common/layout";
    }

    /**
     * 口コミ登録
     * @param productId 商品ID
     * @param dummyUserName 投稿者名
     * @param email メールアドレス
     * @param comment 口コミ内容
     * @param rating 評価（星の数）
     * @param reviewImage 口コミ画像
     * @param principal 認証情報
     * @return 商品一覧画面へリダイレクト
     */
    @PostMapping("/review/add")
    public String addReview(@RequestParam Integer productId,
                            @RequestParam String dummyUserName,
                            @RequestParam String email,
                            @RequestParam String comment,
                            @RequestParam Integer rating,
                            @RequestParam(required = false) MultipartFile reviewImage,
                            Principal principal) {

        reviewService.save(
                productId,
                dummyUserName,
                email,
                comment,
                rating,
                reviewImage,
                principal.getName()
        );

        return "redirect:/product/list";
    }
}

package jp.co.sss.Java_Spring_Test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.sss.Java_Spring_Test.service.ProductService;
import jp.co.sss.Java_Spring_Test.service.SaleService;

@Controller
public class TopController {

    //private final ProductService productService;
    private final SaleService saleService;

    public TopController(ProductService productService,
                         SaleService saleService) {
        //this.productService = productService;
        this.saleService = saleService;
    }

    /**
     * TOP画面表示
     * @param model ビューに渡すデータを格納するモデル
     * @return TOP画面
     */
    @GetMapping("/top")
    public String top(Model model) {

        model.addAttribute("saleMap",
                saleService.getSaleItemsGroupedByCategory());
        model.addAttribute("content", "top");
        model.addAttribute("title", "TOP画面");

        return "common/layout";
    }
}

package jp.co.sss.Java_Spring_Test.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.sss.Java_Spring_Test.entity.Cart;
import jp.co.sss.Java_Spring_Test.entity.User;
import jp.co.sss.Java_Spring_Test.form.OrderForm;
import jp.co.sss.Java_Spring_Test.service.CartService;
import jp.co.sss.Java_Spring_Test.service.OrderService;
import jp.co.sss.Java_Spring_Test.service.UserPrincipal;
import jp.co.sss.Java_Spring_Test.service.UserService;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final CartService cartService;
    private final OrderService orderService;
    private final UserService userService;

    public OrderController(CartService cartService,
                           OrderService orderService,
                           UserService userService) {
        this.cartService = cartService;
        this.orderService = orderService;
        this.userService = userService;
    }

    /**
     * 単品購入
     * @param productId 商品ID
     * @param authentication 認証情報
     * @return 購入詳細画面へリダイレクト
     */
    @PostMapping("/single")
    public String singleOrder(
            @RequestParam Integer productId,
            Authentication authentication) {

        UserPrincipal principal =
                (UserPrincipal) authentication.getPrincipal();
        Integer userId = principal.getUserId();

        cartService.add(userId, productId, 1);

        return "redirect:/order/input";
    }

    /**
     * 購入情報入力画面
     * @param userPrincipal ログインユーザー情報
     * @param model ビューに渡すデータを格納するモデル
     * @return 購入詳細画面
     */
    @GetMapping("/input")
    public String orderInput(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            Model model) {

        Integer userId = userPrincipal.getUserId();
        List<Cart> cartList = cartService.findByUserId(userId);
        int totalAmount = cartService.calculateTotal(cartList);
        User user = userService.findById(userId);

        OrderForm orderForm = new OrderForm();
        if (user != null) {
            orderForm.setName(user.getUserName());
        }

        model.addAttribute("cartList", cartList);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("loginUser", user);
        model.addAttribute("orderForm", orderForm);
        model.addAttribute("content", "order/input");
        model.addAttribute("title", "購入詳細画面");

        return "common/layout";
    }

    /**
     * 注文確認画面
     * @param orderForm 入力された注文情報
     * @param bindingResult バリデーション結果
     * @param userPrincipal ログインユーザー情報
     * @param model ビューに渡すデータを格納するモデル
     * @return バリデーションエラー時は入力画面、成功時は確認画面
     */
    @PostMapping("/confirm")
    public String orderConfirm(
            @Validated @ModelAttribute OrderForm orderForm,
            BindingResult bindingResult,
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            Model model) {

        Integer userId = userPrincipal.getUserId();

        if (bindingResult.hasErrors()) {
            List<Cart> cartList = cartService.findByUserId(userId);
            int totalAmount = cartService.calculateTotal(cartList);
            User user = userService.findById(userId);

            model.addAttribute("cartList", cartList);
            model.addAttribute("totalAmount", totalAmount);
            model.addAttribute("loginUser", user);
            model.addAttribute("content", "order/input");
            model.addAttribute("title", "購入詳細画面");

            return "common/layout";
        }

        List<Cart> cartList = cartService.findByUserId(userId);
        int totalAmount = cartService.calculateTotal(cartList);

        model.addAttribute("cartList", cartList);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("orderForm", orderForm);
        model.addAttribute("content", "order/confirm");
        model.addAttribute("title", "購入確認画面");

        return "common/layout";
    }

    /**
     * 注文確定処理
     * @param userPrincipal ログインユーザー情報
     * @param orderForm 注文情報
     * @param redirectAttributes リダイレクト先に渡すデータ
     * @return 注文完了画面へリダイレクト
     */
    @PostMapping("/submit")
    public String completeOrder(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @ModelAttribute OrderForm orderForm,
            RedirectAttributes redirectAttributes) {

        Integer userId = userPrincipal.getUserId();
        List<Cart> cartList = cartService.findByUserId(userId);
        int totalAmount = cartService.calculateTotal(cartList);

        orderService.completeOrder(userId, cartList, totalAmount);

        redirectAttributes.addFlashAttribute("orderForm", orderForm);
        redirectAttributes.addFlashAttribute("totalAmount", totalAmount);
        redirectAttributes.addFlashAttribute("cartList", cartList);

        return "redirect:/order/complete";
    }

    /**
     * 注文完了画面
     * @param model ビューに渡すデータを格納するモデル
     * @return 注文完了画面
     */
    @GetMapping("/complete")
    public String orderComplete(Model model) {

        model.addAttribute("content", "order/complete");
        model.addAttribute("title", "購入完了画面");

        return "common/layout";
    }
}

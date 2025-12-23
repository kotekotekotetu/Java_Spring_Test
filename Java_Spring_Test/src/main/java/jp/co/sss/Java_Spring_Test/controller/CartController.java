package jp.co.sss.Java_Spring_Test.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.Java_Spring_Test.entity.Cart;
import jp.co.sss.Java_Spring_Test.service.CartService;
import jp.co.sss.Java_Spring_Test.service.UserPrincipal;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * カート一覧画面
     * @param userPrincipal ログインユーザー情報
     * @param model ビューに渡すデータを格納するモデル
     * @return カート一覧画面
     */
    @GetMapping
    public String cartList(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            Model model) {

        Integer userId = userPrincipal.getUserId();
        List<Cart> cartList = cartService.findByUserId(userId);
        int totalAmount = cartService.calculateTotal(cartList);

        int totalQuantity = 0;
        for (Cart cart : cartList) {
            totalQuantity += cart.getQuantity();
        }

        model.addAttribute("cartList", cartList);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("totalQuantity", totalQuantity);
        model.addAttribute("content", "cart/cart");
        model.addAttribute("title", "カート詳細画面");

        return "common/layout";
    }

    /**
     * カート追加処理
     * @param userPrincipal ログインユーザー情報
     * @param productId 商品ID
     * @param quantity 追加数量
     * @param model ビューに渡すデータを格納するモデル
     * @return カート追加完了画面
     */
    @PostMapping("/add")
    public String addToCart(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam Integer productId,
            @RequestParam Integer quantity,
            Model model) {

        Integer userId = userPrincipal.getUserId();
        Cart cart = cartService.add(userId, productId, quantity);

        model.addAttribute("cart", cart);
        model.addAttribute("product", cart.getProduct());
        model.addAttribute("subtotal",
                cart.getProduct().getIncludeTax() * cart.getQuantity());
        model.addAttribute("content", "cart/add");
        model.addAttribute("title", "カートに追加しました");

        return "common/layout";
    }

    /**
     * カート数量変更
     * @param userPrincipal ログインユーザー情報
     * @param cartId カートID
     * @param quantity 変更後の数量
     * @return カート一覧画面へリダイレクト
     */
    @PostMapping("/update")
    public String updateQuantity(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam Integer cartId,
            @RequestParam Integer quantity) {

        Integer userId = userPrincipal.getUserId();
        cartService.updateQuantity(userId, cartId, quantity);

        return "redirect:/cart";
    }

    /**
     * カート削除
     * @param userPrincipal ログインユーザー情報
     * @param cartId 削除対象のカートID
     * @return カート一覧画面へリダイレクト
     */
    @PostMapping("/delete")
    public String deleteCart(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam Integer cartId) {

        Integer userId = userPrincipal.getUserId();
        cartService.delete(userId, cartId);

        return "redirect:/cart";
    }

    /**
     * 在庫切れ・数量不足時の例外ハンドリング
     * @param e 発生した例外
     * @param userPrincipal ログインユーザー情報
     * @param model ビューに渡すデータを格納するモデル
     * @return エラーメッセージ付きカート一覧画面
     */
    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(
            IllegalStateException e,
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            Model model) {

        Integer userId = userPrincipal.getUserId();
        List<Cart> cartList = cartService.findByUserId(userId);
        int totalAmount = cartService.calculateTotal(cartList);

        int totalQuantity = 0;
        for (Cart cart : cartList) {
            totalQuantity += cart.getQuantity();
        }

        model.addAttribute("cartList", cartList);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("totalQuantity", totalQuantity);
        model.addAttribute("errorMessage", e.getMessage());
        model.addAttribute("content", "cart/cart");
        model.addAttribute("title", "カート詳細画面");

        return "common/layout";
    }
}

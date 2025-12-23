package jp.co.sss.Java_Spring_Test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.Java_Spring_Test.entity.Cart;
import jp.co.sss.Java_Spring_Test.entity.Product;
import jp.co.sss.Java_Spring_Test.entity.User;
import jp.co.sss.Java_Spring_Test.repository.CartRepository;
import jp.co.sss.Java_Spring_Test.repository.ProductRepository;
import jp.co.sss.Java_Spring_Test.repository.UserRepository;

/**
 * カートサービス
 */
@Service
@Transactional
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository,
                       UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    /**
     * カート一覧取得
     * @param userId ユーザーID
     * @return カートリスト
     */
    public List<Cart> findByUserId(Integer userId) {
        return cartRepository.findByUser_UserId(userId);
    }

    /**
     * カート追加処理
     * @param userId ユーザーID
     * @param productId 商品ID
     * @param quantity 追加数量
     * @return 追加されたカート情報
     * @throws IllegalArgumentException ユーザーまたは商品が存在しない場合
     * @throws IllegalStateException 在庫切れまたは在庫不足の場合
     */
    public Cart add(Integer userId, Integer productId, Integer quantity) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("ユーザーが存在しません"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("商品が存在しません"));

        if (product.getStock() == 0) {
            throw new IllegalStateException("この商品は在庫切れです");
        }

        if (product.getStock() < quantity) {
            throw new IllegalStateException("在庫が不足しています");
        }

        Cart cart = cartRepository
                .findByUser_UserIdAndProduct_ProductId(userId, productId)
                .orElse(null);

        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart.setProduct(product);
            cart.setQuantity(quantity);
        } else {
            cart.setQuantity(cart.getQuantity() + quantity);
        }

        product.setStock(product.getStock() - quantity);

        productRepository.save(product);
        return cartRepository.save(cart);
    }

    /**
     * カート数量更新
     * @param userId ユーザーID
     * @param cartId カートID
     * @param newQuantity 新しい数量
     * @throws IllegalArgumentException カートが存在しない場合
     * @throws SecurityException 不正な操作の場合
     * @throws IllegalStateException 在庫切れまたは在庫不足の場合
     */
    public void updateQuantity(Integer userId, Integer cartId, Integer newQuantity) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("カートが存在しません"));

        if (!cart.getUser().getUserId().equals(userId)) {
            throw new SecurityException("不正操作です");
        }

        Product product = cart.getProduct();

        int oldQuantity = cart.getQuantity();
        int diff = newQuantity - oldQuantity;

        if (diff > 0) {
            if (product.getStock() == 0) {
                throw new IllegalStateException("在庫切れです");
            }
            if (product.getStock() < diff) {
                throw new IllegalStateException("在庫が不足しています");
            }
            product.setStock(product.getStock() - diff);
        } else if (diff < 0) {
            product.setStock(product.getStock() - diff);
        }

        cart.setQuantity(newQuantity);

        productRepository.save(product);
        cartRepository.save(cart);
    }

    /**
     * カート削除
     * @param userId ユーザーID
     * @param cartId カートID
     * @throws IllegalArgumentException カートが存在しない場合
     * @throws SecurityException 不正な操作の場合
     */
    public void delete(Integer userId, Integer cartId) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("カートが存在しません"));

        if (!cart.getUser().getUserId().equals(userId)) {
            throw new SecurityException("不正操作です");
        }

        Product product = cart.getProduct();

        product.setStock(product.getStock() + cart.getQuantity());

        productRepository.save(product);
        cartRepository.delete(cart);
    }

    /**
     * 合計金額計算
     * @param cartList カートリスト
     * @return 合計金額
     */
    public int calculateTotal(List<Cart> cartList) {

        int total = 0;

        for (Cart cart : cartList) {
            total += cart.getProduct().getIncludeTax()
                    * cart.getQuantity();
        }

        return total;
    }
}

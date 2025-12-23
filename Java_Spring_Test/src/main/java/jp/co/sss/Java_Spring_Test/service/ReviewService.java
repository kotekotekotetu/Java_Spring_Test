package jp.co.sss.Java_Spring_Test.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jp.co.sss.Java_Spring_Test.entity.Product;
import jp.co.sss.Java_Spring_Test.entity.Review;
import jp.co.sss.Java_Spring_Test.entity.User;
import jp.co.sss.Java_Spring_Test.repository.ProductRepository;
import jp.co.sss.Java_Spring_Test.repository.ReviewRepository;
import jp.co.sss.Java_Spring_Test.repository.UserRepository;

/**
 * レビューサービス
 */
@Service
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    private static final String UPLOAD_DIR = "src/main/resources/static/images/reviews/";

    public ReviewService(ReviewRepository reviewRepository,
                         UserRepository userRepository,
                         ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    /**
     * レビュー登録
     * @param productId 商品ID
     * @param dummyUserName 表示用ユーザー名
     * @param email メールアドレス
     * @param comment コメント内容
     * @param rating 評価（星の数）
     * @param reviewImage レビュー画像
     * @param userEmail ログインユーザーのメールアドレス
     * @throws IllegalArgumentException ユーザーまたは商品が存在しない場合
     */
    public void save(Integer productId,
                     String dummyUserName,
                     String email,
                     String comment,
                     Integer rating,
                     MultipartFile reviewImage,
                     String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("ユーザーが存在しません"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("商品が存在しません"));

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setComment(comment);
        review.setRating(rating);
        review.setCreatedAt(LocalDateTime.now());

        review.setDummyUserName(dummyUserName != null && !dummyUserName.isEmpty()
                                ? dummyUserName
                                : user.getUserName());

        if (reviewImage != null && !reviewImage.isEmpty()) {
            try {
                String imagePath = saveImage(reviewImage);
                review.setReviewImgPath(imagePath);
            } catch (IOException e) {
                e.printStackTrace();
                review.setReviewImgPath("");
            }
        } else {
            review.setReviewImgPath("");
        }

        reviewRepository.save(review);
    }

    /**
     * 商品ごとのレビュー一覧取得
     * @param productId 商品ID
     * @return レビューリスト
     */
    public List<Review> findByProductId(Integer productId) {
        return reviewRepository.findByProduct_ProductId(productId);
    }

    /**
     * 画像保存処理
     * @param file アップロードされた画像ファイル
     * @return 保存されたファイルのパス
     * @throws IOException ファイル保存に失敗した場合
     */
    private String saveImage(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return "/images/reviews/" + uniqueFilename;
    }
}

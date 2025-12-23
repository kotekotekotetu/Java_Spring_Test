package jp.co.sss.Java_Spring_Test.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.User;

/**
 * ユーザーリポジトリ
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * メールアドレスでユーザーを取得
     * @param email メールアドレス
     * @return ユーザー情報（存在しない場合は空のOptional）
     */
    Optional<User> findByEmail(String email);
}

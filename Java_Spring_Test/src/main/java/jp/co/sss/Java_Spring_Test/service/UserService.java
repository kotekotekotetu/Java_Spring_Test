package jp.co.sss.Java_Spring_Test.service;

import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jp.co.sss.Java_Spring_Test.entity.User;
import jp.co.sss.Java_Spring_Test.entity.UserDto;
import jp.co.sss.Java_Spring_Test.repository.UserRepository;

/**
 * ユーザーサービス
 */
@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * ログイン処理
     * @param email メールアドレス
     * @return ユーザー詳細情報
     * @throws UsernameNotFoundException ユーザーが存在しない場合
     */
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("ユーザーが存在しません"));
        return new UserPrincipal(user);
    }

    /**
     * メールアドレスでユーザー取得
     * @param email メールアドレス
     * @return ユーザー情報（存在しない場合は空のOptional）
     */
    public Optional<User> findOptionalByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * ユーザーIDでユーザー取得
     * @param userId ユーザーID
     * @return ユーザー情報
     * @throws RuntimeException ユーザーが存在しない場合
     */
    public User findById(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("ユーザーが存在しません"));
    }

    /**
     * ユーザー新規登録
     * @param userDto 登録するユーザー情報
     */
    @Transactional
    public void save(UserDto userDto) {
        User user = new User();
        user.setUserName(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setUserNameKana("");
        user.setPhone("");
        user.setAddress("");

        userRepository.save(user);
    }
}

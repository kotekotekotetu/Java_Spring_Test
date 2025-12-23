package jp.co.sss.Java_Spring_Test.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jp.co.sss.Java_Spring_Test.entity.UserDto;
import jp.co.sss.Java_Spring_Test.service.UserService;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    /**
     * ユーザー登録画面表示
     * @return ユーザー登録画面
     */
    @GetMapping("/register")
    public ModelAndView registerForm() {
        ModelAndView mav = new ModelAndView();
        mav.addObject("user", new UserDto());
        mav.setViewName("register");
        return mav;
    }

    /**
     * ユーザー登録処理
     * @param userDto 入力されたユーザー情報
     * @param result バリデーション結果
     * @return 登録成功時はログイン画面、失敗時は登録画面
     */
    @PostMapping("/register")
    public ModelAndView register(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult result) {

        ModelAndView mav = new ModelAndView();

        if (result.hasErrors()) {
            mav.setViewName("register");
            return mav;
        }

        if (!userDto.getPassword().equals(userDto.getPasswordConfirm())) {
            result.rejectValue(
                    "passwordConfirm",
                    "error.passwordConfirm",
                    "パスワードが一致しません");
            mav.setViewName("register");
            return mav;
        }

        if (userService.findOptionalByEmail(userDto.getEmail()).isPresent()) {
            result.rejectValue(
                    "email",
                    "error.email",
                    "このメールアドレスは既に使用されています");
            mav.setViewName("register");
            return mav;
        }

        userService.save(userDto);

        mav.setViewName("login");
        return mav;
    }
}

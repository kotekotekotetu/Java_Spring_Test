package jp.co.sss.Java_Spring_Test.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.sss.Java_Spring_Test.service.UserPrincipal;

@Controller
@RequestMapping("/mypage")
public class MyPageController {

    /**
     * マイページ表示
     * @param userPrincipal ログインユーザー情報
     * @param model ビューに渡すデータを格納するモデル
     * @return マイページ画面
     */
    @GetMapping
    public String myPage(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            Model model) {

        model.addAttribute("user", userPrincipal.getUser());
        model.addAttribute("content", "mypage/index");
        model.addAttribute("title", "マイページ");

        return "common/layout";
    }
}

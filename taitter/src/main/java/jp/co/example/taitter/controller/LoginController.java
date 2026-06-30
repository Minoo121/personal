package jp.co.example.taitter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;

import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.form.LoginForm;
import jp.co.example.taitter.entity.form.PostForm;
import jp.co.example.taitter.service.TaitterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
    HttpSession session;
    TaitterService taitterService;

    public LoginController(HttpSession session, TaitterService taitterService) {
        this.session = session;
        this.taitterService = taitterService;
    }

    @GetMapping(value = { "/", "index" })
    public String index(@ModelAttribute("login") LoginForm loginForm, Model model) {
        return "index";
    }

    @PostMapping(value = "index")
    public String newAftIndex(@Validated @ModelAttribute("login") LoginForm loginForm, BindingResult bindingResult,
            Model model) {
        // TODO: process POST request
        return "index";
    }

    @PostMapping(value = "login", params = "login")
    public String login(@Validated @ModelAttribute("login") LoginForm loginForm, BindingResult bindingResult,
            @ModelAttribute("post") PostForm postForm, Model model) {
        if (bindingResult.hasErrors()) {
            return "index";
        }
        if (taitterService.findAllUser() == null) {
            return "index";
        }
        for (User u : taitterService.findAllUser()) {
            // 合致した時点で遷移する
            if (u.getUserName().equals(loginForm.getUserName())
                    && (u.getPassword().equals(loginForm.getPassword()))) {
                // 合致したユーザーをセッションに保存
                session.setAttribute("User", u);
                return "forward:home";
            }
        }
        model.addAttribute("msg", "ユーザー名もしくはパスワードが正しくありません");
        return "index";
    }

    @PostMapping(value = "login", params = "new")
    public String newlogin(@ModelAttribute("login") LoginForm loginForm, Model model) {
        loginForm.setUserName("");
        loginForm.setPassword(null);
        return "entry";
    }

}

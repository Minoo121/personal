package jp.co.example.taitter.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.UserAndPost;
import jp.co.example.taitter.entity.form.LoginForm;
import jp.co.example.taitter.entity.form.PostForm;
import jp.co.example.taitter.entity.form.SearchForm;
import jp.co.example.taitter.service.TaitterService;
import jp.co.example.taitter.util.Utility;

@Controller
public class MenuContoller {
    HttpSession session;
    TaitterService taitterService;
    Utility util = new Utility();

    public MenuContoller(HttpSession session, TaitterService taitterService) {
        this.session = session;
        this.taitterService = taitterService;
    }

    @PostMapping("home")
    public String home(@ModelAttribute("post") PostForm postForm, Model model) {
        // TODO: process POST request
        List<UserAndPost> list = taitterService.findAllPost();
        list = util.acquisitionElapsed(list);
        if (list.isEmpty()) {
            return "home";
        }
        for (int i = 0; i < list.size(); i++) {
            UserAndPost userAndPost = list.get(i);
            userAndPost.setDeleteFlag(
                    taitterService.findDeleteFlag(userAndPost.getUserId(), userAndPost.getPostId()).getDeleteFlag());
            list.set(i, userAndPost);
        }
        for (UserAndPost u : list) {
            System.out.println(u.getDeleteFlag());
            System.out.println("---------------------------");
        }
        model.addAttribute("list", list);
        return "home";
    }

    @PostMapping("search")
    public String search(@ModelAttribute("search") SearchForm searchForm, Model model) {
        // TODO: process POST request
        return "search";
    }

    @PostMapping("profile")
    public String profile(Model model) {
        // TODO: process POST request
        User user = (User) session.getAttribute("User");
        List<UserAndPost> list = taitterService.findOnlyPost(user.getUserName());
        list = util.acquisitionElapsed(list);
        if (!list.isEmpty()) {
            model.addAttribute("list", list);
        }
        for (int i = 0; i < list.size(); i++) {
            UserAndPost userAndPost = list.get(i);
            userAndPost.setDeleteFlag(
                    taitterService.findDeleteFlag(userAndPost.getUserId(), userAndPost.getPostId()).getDeleteFlag());
            list.set(i, userAndPost);
        }
        return "profile";
    }

    @PostMapping("logout")
    public String logout(@ModelAttribute("login") LoginForm loginForm, Model model) {
        // TODO: process POST request
        session.invalidate();
        return "index";
    }

}

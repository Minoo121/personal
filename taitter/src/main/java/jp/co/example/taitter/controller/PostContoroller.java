package jp.co.example.taitter.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jp.co.example.taitter.entity.Delete;
import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.UserAndPost;
import jp.co.example.taitter.entity.form.PostForm;
import jp.co.example.taitter.entity.form.SearchForm;
import jp.co.example.taitter.service.TaitterService;
import jp.co.example.taitter.util.Utility;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PostContoroller {
    HttpSession session;
    TaitterService taitterService;
    Utility util = new Utility();

    public PostContoroller(HttpSession session, TaitterService taitterService) {
        this.session = session;
        this.taitterService = taitterService;
    }

    @PostMapping("post")
    public String post(@ModelAttribute("post") PostForm postForm, Model model) {
        // TODO: process POST request
        if (postForm.getPostContent().isEmpty()) {
            return "forward:home";
        }
        User user = (User) session.getAttribute("User");
        taitterService.insertPost(user.getUserId(), postForm.getPostContent());
        List<UserAndPost> list = taitterService.findAllPost();
        UserAndPost userAndPost = list.getLast();
        // goodsテーブルにインサート
        if (taitterService.findDeleteFlag(user.getUserId(), userAndPost.getPostId()) == null) {
            taitterService.insertDeleteFlag(user.getUserId(), userAndPost.getPostId());// デクリメントテーブルにインサート.
        }

        return "forward:home";
    }

    @PostMapping("searchPost")
    public String searchPost(@ModelAttribute("search") SearchForm searchForm, Model model) {
        // TODO: process POST request
        List<UserAndPost> list = taitterService.findpostContentPost(searchForm.getPostContent());
        util.acquisitionElapsed(list);
        if (!list.isEmpty()) {
            model.addAttribute("list", list);
        }
        for (int i = 0; i < list.size(); i++) {
            UserAndPost userAndPost = list.get(i);
            userAndPost.setDeleteFlag(
                    taitterService.findDeleteFlag(userAndPost.getUserId(), userAndPost.getPostId()).getDeleteFlag());
            list.set(i, userAndPost);
        }
        return "search";
    }

    @PostMapping("updateLikes")
    @ResponseBody
    public Integer updateLikes(Model model, @RequestParam("postId") Integer postId) {
        // TODO: process POST request
        User user = (User) session.getAttribute("User");// セッションからユーザー情報の取得.
        Delete decrement = null;
        // デクリメントフラグが取得できなかった場合（生成されていない）.
        if (taitterService.findDeleteFlag(user.getUserId(), postId) == null) {
            taitterService.insertDeleteFlag(user.getUserId(), postId);// デクリメントテーブルにインサート.
        }
        decrement = taitterService.findDeleteFlag(user.getUserId(), postId);// デクリメントフラグの取得.
        taitterService.updateDeleteFlag(user.getUserId(), postId);// デクリメントフラグの反転.
        taitterService.updatePostGood(user.getUserId(), postId, decrement);// グッド数の増加.
        Integer postGood = taitterService.findOnlyPost(postId).getPostGood();
        return postGood;
    }

}

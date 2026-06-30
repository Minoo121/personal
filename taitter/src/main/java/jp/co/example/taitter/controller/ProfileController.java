package jp.co.example.taitter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.form.DeleteForm;
import jp.co.example.taitter.entity.form.LoginForm;
import jp.co.example.taitter.entity.form.UpdateForm;
import jp.co.example.taitter.service.TaitterService;

@Controller
public class ProfileController {
    HttpSession session;
    TaitterService taitterService;

    public ProfileController(HttpSession session, TaitterService taitterService) {
        this.session = session;
        this.taitterService = taitterService;
    }

    @PostMapping(value = "entry", params = "yes")
    public String entry(@Validated @ModelAttribute("login") LoginForm loginForm, BindingResult bindingResult,
            Model model) {
        if (taitterService.findAllUser() != null) {
            for (User u : taitterService.findAllUser()) {
                if ((u.getUserName()).equals(loginForm.getUserName())) {
                    model.addAttribute("msg", "同じ名前のユーザーが存在します");
                    return "entry";
                }
            }
        }
        // TODO: process POST request
        if (bindingResult.hasErrors()) {
            return "entry";
        }
        taitterService.insertUser(loginForm.getUserName(), loginForm.getPassword());
        return "index";
    }

    @PostMapping(value = "entry", params = "no")
    public String postMethodName(@ModelAttribute("login") LoginForm loginForm, Model model) {
        // TODO: process POST request
        return "index";
    }

    @PostMapping("delete")
    public String delete(@ModelAttribute("delete") DeleteForm deleteForm, Model model) {
        // TODO: process POST request
        User user = (User) session.getAttribute("User");
        deleteForm.setUserName(user.getUserName());
        return "delete";
    }

    @PostMapping("update")
    public String update(@ModelAttribute("update") UpdateForm updateForm, Model model) {
        // TODO: process POST request
        User user = (User) session.getAttribute("User");
        updateForm.setBefUserName(user.getUserName());
        return "update";
    }

    @PostMapping(value = "update", params = "yes")
    public String updateYes(@Validated @ModelAttribute("update") UpdateForm updateForm, BindingResult bindingResult,
            @ModelAttribute("login") LoginForm loginForm,
            Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println("エラー");
            return "update";
        }
        if (updateForm.getAftUserName().equals("") && updateForm.getNewpassword() == null
                && updateForm.getUserIntro().equals("")) {
            model.addAttribute("msg", "変更点がありません");
            return "update";

        }
        if (taitterService.findAllUser() != null) {
            for (User u : taitterService.findAllUser()) {
                if ((u.getUserName()).equals(updateForm.getAftUserName())) {
                    model.addAttribute("msg", "同じ名前のユーザーが存在します");
                    return "update";
                }
            }
        }
        // TODO: process POST request
        taitterService.updateUser(updateForm.getBefUserName(), updateForm.getAftUserName(), updateForm.getNewpassword(),
                updateForm.getUserIntro());
        session.invalidate();
        return "index";
    }

    @PostMapping(value = "update", params = "no")
    public String updateNo(@ModelAttribute("update") UpdateForm updateForm, Model model) {
        // TODO: process POST request

        return "forward:profile";
    }

    @PostMapping(value = "delete", params = "yes")
    public String deleteYes(@ModelAttribute("delete") DeleteForm deleteForm,
            @ModelAttribute("login") LoginForm loginForm, Model model) {
        // TODO: process POST request
        taitterService.deleateUser(deleteForm.getUserName());
        session.invalidate();
        return "index";
    }

    @PostMapping(value = "delete", params = "no")
    public String deleteNo(@ModelAttribute("delete") DeleteForm deleteForm, Model model) {
        // TODO: process POST request

        return "forward:profile";
    }

}

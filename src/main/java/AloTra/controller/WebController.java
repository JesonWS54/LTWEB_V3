package AloTra.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Bỏ @RequestMapping("/alotra") ở đây
public class WebController {

    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/alotra"; // Chuyển hướng sang /alotra
    }

    // Trang chủ
    @GetMapping("/alotra") // Thêm /alotra vào đây
    public String home(Model model) {
        return "web/index";
    }

    // Trang đăng nhập
    @GetMapping("/alotra/login") // Thêm /alotra vào đây
    public String login(Model model) {
        return "web/login";
    }

    // Trang đăng ký
    @GetMapping("/alotra/register") // Thêm /alotra vào đây
    public String register(Model model) {
        return "web/register";
    }
}
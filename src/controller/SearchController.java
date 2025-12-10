package controller;

import dao.GraduationDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {

    @Autowired
    private GraduationDAO graduationDAO;

    // --- FORM 1: Tìm kiếm cơ bản ---
    @GetMapping("/tim-kiem-sv")
    public String searchBasic(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("listSV", graduationDAO.timKiemSinhVien(keyword));
            model.addAttribute("keyword", keyword); // Giữ lại từ khóa ở ô input
        }
        return "search_sinh_vien";
    }

    // --- FORM 2: Tìm kiếm việc làm ---
    @GetMapping("/tim-kiem-viec-lam")
    public String searchJob(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("listJob", graduationDAO.timKiemViecLam(keyword));
            model.addAttribute("keyword", keyword);
        }
        return "search_viec_lam";
    }
}
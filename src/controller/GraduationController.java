package controller;

import dao.GraduationDAO;
import dto.SinhVienTotNghiepDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GraduationController {
    @Autowired
    private GraduationDAO graduationDAO;

    @GetMapping("/nhap-tot-nghiep")
    public String showForm(Model model) {
        model.addAttribute("formDTO", new SinhVienTotNghiepDTO());

        model.addAttribute("listTruong", graduationDAO.getAllTruong());
        model.addAttribute("listNganh", graduationDAO.getAllNganh());

        return "form_tot_nghiep";
    }
    @PostMapping("/luu-tot-nghiep")
    public String saveForm(@Valid @ModelAttribute("formDTO") SinhVienTotNghiepDTO dto,
                           BindingResult result,
                           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("listTruong", graduationDAO.getAllTruong());
            model.addAttribute("listNganh", graduationDAO.getAllNganh());
            return "form_tot_nghiep";
        }

        try {
            graduationDAO.saveData(dto);
            return "redirect:/thanh-cong";
        } catch (Exception e) {
            model.addAttribute("errorMsg", "Lỗi khi lưu dữ liệu: " + e.getMessage());
            return "form_tot_nghiep";
        }
    }
}

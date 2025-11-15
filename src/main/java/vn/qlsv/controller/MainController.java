package main.java.vn.qlsv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import main.java.vn.qlsv.dao.AppDAO;
import main.java.vn.qlsv.model.KhaiBaoForm;
import main.java.vn.qlsv.model.ThongTinViecLamDTO;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Controller
public class MainController {

    @Autowired
    private AppDAO appDAO;

    // ======= FORM KHAI BÁO =======
    @GetMapping("/khai-bao")
    public String showKhaiBaoForm(Model model) {
        model.addAttribute("form", new KhaiBaoForm());
        return "khai-bao";
    }

    @PostMapping("/khai-bao")
    public String doKhaiBao(@ModelAttribute("form") KhaiBaoForm form,
                            @RequestParam("ngayTNStr") String ngayTNStr,
                            Model model) {
        List<String> errors = new ArrayList<>();

        if (form.getSoCMND() == null || form.getSoCMND().trim().isEmpty())
            errors.add("Số CMND bắt buộc nhập");
        if (form.getMaTruong() == null || form.getMaTruong().trim().isEmpty())
            errors.add("Phải nhập Mã trường");
        if (form.getMaNganh() == null || form.getMaNganh().trim().isEmpty())
            errors.add("Phải nhập Mã ngành");

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            form.setNgayTN(sdf.parse(ngayTNStr));
        } catch (Exception e) {
            errors.add("Ngày tốt nghiệp không hợp lệ");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            return "khai-bao";
        }

        appDAO.saveKhaiBao(form);
        return "khai-bao-ok";
    }

    // ======= TÌM KIẾM CƠ BẢN SINH VIÊN =======
    @GetMapping("/tim-sv")
    public String showTimSv() {
        return "tim-sv";
    }

    @PostMapping("/tim-sv")
    public String doTimSv(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("list", appDAO.searchSinhVien(keyword));
        return "tim-sv";
    }

    // ======= TÌM TỐT NGHIỆP + VIỆC LÀM =======
    @GetMapping("/tim-viec")
    public String showTimViec() {
        return "tim-viec";
    }

    @PostMapping("/tim-viec")
    public String doTimViec(@RequestParam("keyword") String keyword, Model model) {
        List<ThongTinViecLamDTO> list = appDAO.searchViecLam(keyword);
        model.addAttribute("list", list);
        return "tim-viec";
    }
}


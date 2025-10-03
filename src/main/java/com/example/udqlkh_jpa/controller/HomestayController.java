package com.example.udqlkh_jpa.controller;

import com.example.udqlkh_jpa.model.Homestay;
import com.example.udqlkh_jpa.service.ICityService;
import com.example.udqlkh_jpa.service.IHomestayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/homestays")
public class HomestayController {

    @Autowired
    private IHomestayService homestayService;

    @Autowired
    private ICityService cityService;

    @GetMapping("")
    public String index(Model model) {
        List<Homestay> homestays = homestayService.findAll();
        model.addAttribute("homestays", homestays);
        return "index";
    }

    // Tạo mới
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("homestay", new Homestay());
        model.addAttribute("cities", cityService.findAll());
        return "create";
    }

    @PostMapping("/save")
    public String save(Homestay homestay, RedirectAttributes redirect) {
        homestayService.save(homestay);
        redirect.addFlashAttribute("success", "Thêm homestay thành công!");
        return "redirect:/homestays";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("homestay", homestayService.findById(id));
        model.addAttribute("cities", cityService.findAll());
        return "update";
    }

    @PostMapping("/update")
    public String update(Homestay homestay, RedirectAttributes redirect) {
        homestayService.save(homestay);
        redirect.addFlashAttribute("success", "Cập nhật homestay thành công!");
        return "redirect:/homestays";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, Model model) {
        model.addAttribute("homestay", homestayService.findById(id));
        return "delete";
    }

    @PostMapping("/delete")
    public String delete(Homestay homestay, RedirectAttributes redirect) {
        homestayService.remove(homestay.getId());
        redirect.addFlashAttribute("success", "Xóa homestay thành công!");
        return "redirect:/homestays";
    }

    @GetMapping("/{id}/view")
    public String view(@PathVariable Integer id, Model model) {
        model.addAttribute("homestay", homestayService.findById(id));
        return "view";
    }
}

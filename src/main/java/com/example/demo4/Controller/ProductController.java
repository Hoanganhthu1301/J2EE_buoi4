package com.example.demo4.Controller;

import com.example.demo4.Model.Product;
import com.example.demo4.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ================= LIST =================
    @GetMapping({"/", "/list"})
    public String list(Model model) {
        model.addAttribute("products", service.getAll());
        model.addAttribute("product", new Product());
        return "list";
    }

    // ================= ADD =================
    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult result,
                             @RequestParam("file") MultipartFile file,
                             Model model) throws IOException {

        if (result.hasErrors()) {
            model.addAttribute("products", service.getAll());
            return "list";   // quay lại form để hiện lỗi
        }

        if (!file.isEmpty()) {
            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));
            product.setImage(fileName);
        }

        service.add(product);
        return "redirect:/";
    }

    // ================= DELETE =================
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/";
    }

    // ================= EDIT FORM =================
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        Product product = service.findById(id);
        model.addAttribute("product", product);
        return "edit";
    }

    // ================= UPDATE =================
    @PostMapping("/update")
    public String update(@ModelAttribute Product product,
                         @RequestParam("file") MultipartFile file) throws IOException {

        Product oldProduct = service.findById(product.getId());

        if (!file.isEmpty()) {

            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = file.getOriginalFilename();
            File saveFile = new File(uploadDir + fileName);

            file.transferTo(saveFile);

            product.setImage(fileName);
        } else {
            // Giữ ảnh cũ nếu không upload ảnh mới
            product.setImage(oldProduct.getImage());
        }

        service.update(product);
        return "redirect:/";
    }
}
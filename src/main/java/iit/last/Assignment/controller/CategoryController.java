package iit.last.Assignment.controller;

import iit.last.Assignment.service.CategoryService;
import iit.last.Assignment.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping({"", "/"})
    public String showCategoryList(Model model, @RequestParam(value = "edit", required = false) Long editId) {
        model.addAttribute("categories", categoryService.getAllCategories());
        if (editId != null) {
            Category category = categoryService.getCategoryById(editId);
            if (category != null) {
                model.addAttribute("selectedCategory", category);
            } else {
                model.addAttribute("error", "Category not found.");
            }
        }
        return "category_management";
    }

    @GetMapping("/add")
    public String showAddCategoryPage(Model model) {
        model.addAttribute("category", new Category());
        return "category_add";
    }

    @PostMapping("/add")
    public String addCategory(@Validated @ModelAttribute Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "category_add";
        }
        categoryService.saveCategory(category);
        model.addAttribute("Add New Category", new Category());
        model.addAttribute("successMessage", "Added new Category successfully!");
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String showEditCategoryPage(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            model.addAttribute("error", "Category not found.");
            return "redirect:/categories";
        }
        model.addAttribute("category", category);
        return "category_edit";
    }

    @PostMapping("/edit")
    public String editCategory(@Validated @ModelAttribute Category category, BindingResult result) {
        if (result.hasErrors()) {
            return "category_edit";
        }
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}

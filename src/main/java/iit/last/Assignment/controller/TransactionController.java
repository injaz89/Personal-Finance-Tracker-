package iit.last.Assignment.controller;

import iit.last.Assignment.models.Transaction;
import iit.last.Assignment.service.CategoryService;
import iit.last.Assignment.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping({"/add"})
    public String showTransactionEntryPage(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("incomeCategories", categoryService.getCategoriesByType("INCOME"));
        model.addAttribute("expenseCategories", categoryService.getCategoriesByType("EXPENSE"));
        return "transaction_entry";
    }

    @PostMapping({"/add"})
    public String addTransaction(@Valid @ModelAttribute Transaction transaction, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("incomeCategories", categoryService.getCategoriesByType("INCOME"));
            model.addAttribute("expenseCategories", categoryService.getCategoriesByType("EXPENSE"));
            return "transaction_entry";
        }
        transactionService.saveTransaction(transaction);
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("successMessage", "Transaction added successfully!");
        return "transaction_entry";
    }

    @GetMapping({"/history"})
    public String showTransactionHistory(
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate,
            Model model) {

        LocalDate start = startDate != null && !startDate.isEmpty() ? LocalDate.parse(startDate) : null;
        LocalDate end = endDate != null && !endDate.isEmpty() ? LocalDate.parse(endDate) : null;

        model.addAttribute("transactions", transactionService.getFilteredTransactions(type, category, start, end));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("selectedType", type);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "transaction_history";
    }
}

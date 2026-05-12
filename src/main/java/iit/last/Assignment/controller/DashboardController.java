package iit.last.Assignment.controller;

import iit.last.Assignment.models.Transaction;
import iit.last.Assignment.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private TransactionService transactionService;


    @GetMapping({"", "/"})
    public String showDashboard(Model model) {
        double totalIncome = transactionService.calculateTotalIncome();
        double totalExpenses = transactionService.calculateTotalExpenses();
        List<Transaction> recentTransactions = transactionService.getRecentTransactions();

        model.addAttribute("totalIncome", totalIncome);
        model.addAttribute("totalExpenses", totalExpenses);
        model.addAttribute("recentTransactions", recentTransactions);
        model.addAttribute("currentPage", "home");

        return "dashboard";
    }


    @GetMapping("/transactions/add")
    public String showTransactionEntry(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("currentPage", "transactionEntry");
        return "transaction_entry";
    }


    @PostMapping("/transactions/add")
    public String addTransaction(@Valid @ModelAttribute Transaction transaction, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "transaction_entry";
        }
        transactionService.saveTransaction(transaction);
        return "redirect:/dashboard";
    }


    @GetMapping("/transactions/history")
    public String showTransactionHistory(Model model) {
        List<Transaction> transactionHistory = transactionService.getTransactionHistory();
        model.addAttribute("transactionHistory", transactionHistory);
        model.addAttribute("currentPage", "transactionHistory");
        return "transaction_history";
    }


    @GetMapping("/categories")
    public String showCategoryManagement(Model model) {
        model.addAttribute("currentPage", "categoryManagement");
        return "category_management";
    }
}

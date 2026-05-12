package iit.last.Assignment.service;

import iit.last.Assignment.repository.TransactionRepository;
import iit.last.Assignment.TransactionType;
import iit.last.Assignment.models.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getFilteredTransactions(String type, String category, LocalDate startDate, LocalDate endDate) {
        List<Transaction> allTransactions = transactionRepository.findAll();
        List<Transaction> filteredTransactions = new ArrayList<>();

        for (Transaction t : allTransactions) {
            boolean matchesType = (type == null || type.isEmpty() || t.getType().toString().equals(type));
            boolean matchesCategory = (category == null || category.isEmpty() || t.getCategory().equals(category));
            boolean matchesStartDate = (startDate == null || !t.getTransactionDate().isBefore(startDate));
            boolean matchesEndDate = (endDate == null || !t.getTransactionDate().isAfter(endDate));

            if (matchesType && matchesCategory && matchesStartDate && matchesEndDate) {
                filteredTransactions.add(t);
            }
        }

        return filteredTransactions;
    }


    public double calculateTotalIncome() {
        List<Transaction> allTransactions = transactionRepository.findAll();
        double totalIncome = 0.0;

        for (Transaction t : allTransactions) {
            if (t.getType() == TransactionType.INCOME) {
                totalIncome += t.getAmount();
            }
        }

        return totalIncome;
    }


    public double calculateTotalExpenses() {
        List<Transaction> allTransactions = transactionRepository.findAll();
        double totalExpenses = 0.0;

        for (Transaction t : allTransactions) {
            if (t.getType() == TransactionType.EXPENSE) {
                totalExpenses += t.getAmount();
            }
        }

        return totalExpenses;
    }

    public List<Transaction> getRecentTransactions() {
        return transactionRepository.findTop10ByOrderByTransactionDateDesc();
    }

    public void saveTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionHistory() {
        return transactionRepository.findAllByOrderByTransactionDateDesc();
    }
}

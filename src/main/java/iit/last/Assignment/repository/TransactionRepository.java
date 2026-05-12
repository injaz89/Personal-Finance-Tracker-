package iit.last.Assignment.repository;
import iit.last.Assignment.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findAll();

    List<Transaction> findTop10ByOrderByTransactionDateDesc();

    List<Transaction> findAllByOrderByTransactionDateDesc();
}

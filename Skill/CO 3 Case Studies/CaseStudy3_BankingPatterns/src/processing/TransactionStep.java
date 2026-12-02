package case3.processing;
import case3.domain.Transaction;
public interface TransactionStep { void execute(Transaction transaction, long amountPaise); }

package case3.processing;
import case3.domain.Transaction;
public final class ValidationDecorator extends TransactionDecorator {
    public ValidationDecorator(TransactionStep next){super(next);}
    public void execute(Transaction tx,long amount){
        if(amount<=0) throw new IllegalArgumentException("Amount must be positive");
        if(tx.state()!=case3.domain.TransactionState.VALIDATED) throw new IllegalStateException("Transaction must be VALIDATED");
        next.execute(tx,amount);
    }
}
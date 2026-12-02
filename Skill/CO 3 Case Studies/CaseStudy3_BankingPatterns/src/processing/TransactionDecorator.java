package case3.processing;
import case3.domain.Transaction;
public abstract class TransactionDecorator implements TransactionStep {
    protected final TransactionStep next;
    protected TransactionDecorator(TransactionStep next){this.next=next;}
}
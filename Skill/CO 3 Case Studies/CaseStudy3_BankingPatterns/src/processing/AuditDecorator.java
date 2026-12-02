package case3.processing;
import case3.domain.Transaction;
public final class AuditDecorator extends TransactionDecorator {
    public AuditDecorator(TransactionStep next){super(next);}
    public void execute(Transaction tx,long amount){
        System.out.println("AUDIT START "+tx.id());
        try { next.execute(tx,amount); }
        finally { System.out.println("AUDIT END "+tx.id()); }
    }
}
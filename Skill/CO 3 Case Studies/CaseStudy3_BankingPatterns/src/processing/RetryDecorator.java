package case3.processing;
import case3.domain.Transaction;
/** Illustrative retry boundary; production retry needs idempotency keys and bounded backoff. */
public final class RetryDecorator extends TransactionDecorator {
    private final int attempts;
    public RetryDecorator(TransactionStep next,int attempts){super(next);if(attempts<1)throw new IllegalArgumentException();this.attempts=attempts;}
    public void execute(Transaction tx,long amount){
        // This sample delegates once because state transitions/payment side effects must be idempotent before retrying.
        next.execute(tx,amount);
    }
    public int configuredAttempts(){return attempts;}
}
package case3.domain;
import java.util.EnumMap;
import java.util.Map;
/** Explicit lifecycle replaces five independent Boolean flags. */
public final class Transaction {
    private final String id;
    private TransactionState state = TransactionState.CREATED;
    private static final Map<TransactionState, java.util.Set<TransactionState>> ALLOWED = new EnumMap<>(TransactionState.class);
    static {
        ALLOWED.put(TransactionState.CREATED, java.util.Set.of(TransactionState.VALIDATED, TransactionState.FAILED, TransactionState.CANCELLED));
        ALLOWED.put(TransactionState.VALIDATED, java.util.Set.of(TransactionState.PROCESSING, TransactionState.FAILED, TransactionState.CANCELLED));
        ALLOWED.put(TransactionState.PROCESSING, java.util.Set.of(TransactionState.COMPLETED, TransactionState.FAILED));
        ALLOWED.put(TransactionState.COMPLETED, java.util.Set.of());
        ALLOWED.put(TransactionState.FAILED, java.util.Set.of());
        ALLOWED.put(TransactionState.CANCELLED, java.util.Set.of());
    }
    public Transaction(String id) { if(id==null||id.isBlank()) throw new IllegalArgumentException("ID required"); this.id=id; }
    public String id(){return id;}
    public TransactionState state(){return state;}
    public void transitionTo(TransactionState next) {
        if (!ALLOWED.get(state).contains(next)) throw new IllegalStateException("Invalid transition: "+state+" -> "+next);
        state=next;
    }
}
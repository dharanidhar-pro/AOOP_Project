package case3.adapters;
public final class ProviderTwo {
    public int debitCustomer(String customerCode, long amountPaise) {
        System.out.println("ProviderTwo API: debitCustomer(" + customerCode + ", " + amountPaise + ")");
        return 200;
    }
}
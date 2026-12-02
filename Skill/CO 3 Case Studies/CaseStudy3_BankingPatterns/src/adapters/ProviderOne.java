package case3.adapters;
public final class ProviderOne {
    public String makePayment(String account, long paise) {
        System.out.println("ProviderOne API: makePayment(" + account + ", " + paise + ")");
        return "P1-" + account;
    }
}
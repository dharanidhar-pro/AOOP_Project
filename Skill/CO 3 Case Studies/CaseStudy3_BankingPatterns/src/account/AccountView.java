package case3.account;
/** Bridge abstraction: view delegates rendering to an independent renderer implementation. */
public final class AccountView {
    private final AccountComponent account; private final AccountRenderer renderer;
    public AccountView(AccountComponent account,AccountRenderer renderer){this.account=account;this.renderer=renderer;}
    public String render(){return renderer.render(account.description(),account.balancePaise());}
}
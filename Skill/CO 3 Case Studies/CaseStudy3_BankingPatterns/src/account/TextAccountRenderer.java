package case3.account;
public final class TextAccountRenderer implements AccountRenderer {
    public String render(String name,long balance){return name+": Rs."+(balance/100.0);}
}
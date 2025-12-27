package patterns.chain;

public abstract class TicketCheck {
    protected TicketCheck next;

    public void setNext(TicketCheck next) {
        this.next = next;
    }

    public abstract void check(String ticket);
}

package patterns.chain;

public class CodeCheck extends TicketCheck{
    @Override
    public void check(String ticket) {
        if (ticket.contains("CODE_OK")) {
            System.out.println("Код билета корректен");
        } else {
            System.out.println("Неверный код билета");
        }
    }
}

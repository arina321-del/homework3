package patterns.chain;

public class DateCheck extends TicketCheck{
    @Override
    public void check(String ticket) {
        if (ticket.contains("DATE_OK")) {
            System.out.println("Дата билета корректна");
            if (next != null) {
                next.check(ticket);
            }
        } else {
            System.out.println("Ошибка даты");
        }
    }
}

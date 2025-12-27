package patterns.chain;

public class Chain {
    public static void main(String[] args) {

        TicketCheck dateCheck = new DateCheck();
        TicketCheck codeCheck = new CodeCheck();

        dateCheck.setNext(codeCheck);

        dateCheck.check("DATE_OK_CODE_OK");
    }
}

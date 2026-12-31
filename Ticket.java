

enum TicketStatus {
    OPEN,
    IN_PROGRESS,
    CLOSED
}

class InvalidTicketException extends Exception {
    public InvalidTicketException(String message) {
        super(message);
    }
}

public class Ticket {
    int ticketId;
    String customerName;
    String issue;
    String priority;
    TicketStatus status;

    public Ticket(int ticketId, String customerName,
                  String issue, String priority, TicketStatus status) {

        this.ticketId = ticketId;
        this.customerName = customerName;
        this.issue = issue;
        this.priority = priority;
        this.status = status;
    }

    public void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Customer: " + customerName);
        System.out.println("Issue: " + issue);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
        System.out.println("---------------------------");
    }
}

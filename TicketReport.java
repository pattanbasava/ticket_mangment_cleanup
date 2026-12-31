
public class TicketReport {
    public void generateReport(TicketManager manager) {
        int total = manager.tickets.size();
        int open = 0;
        int inProgress = 0;
        int closed = 0;

        for (Ticket t : manager.tickets) {

            if (t.status == TicketStatus.OPEN) {
                open++;
            }
            else if (t.status == TicketStatus.IN_PROGRESS) {
                inProgress++;
            }
            else if (t.status == TicketStatus.CLOSED) {
                closed++;
            }
        }
        System.out.println("\n===== TICKET REPORT =====");
        System.out.println("Total Tickets: " + total);
        System.out.println("Open Tickets: " + open);
        System.out.println("In Progress: " + inProgress);
        System.out.println("Closed Tickets: " + closed);
        System.out.println("=========================");
    }
    public void displayCleanupReport(TicketManager manager,
                                     int removedCount) {
        System.out.println("\nActive Tickets:");
        if (manager.tickets.isEmpty()) {
            System.out.println("No active tickets.");
        }
        else {
            for (Ticket t : manager.tickets) {
                System.out.println(t.ticketId + " "
                        + t.issue + " " + t.status);
            }
        }
        System.out.println("Removed Tickets: " + removedCount);
        System.out.println("Remaining Tickets: "
                + manager.tickets.size());
    }
}

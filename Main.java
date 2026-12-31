
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicketManager manager = new TicketManager();
        TicketCleanup cleanup = new TicketCleanup();
        TicketReport report = new TicketReport();

        try {
            System.out.println("enter the number of tickets");
            int n = sc.nextInt();

            if (n < 1 || n > 100) {
                throw new InvalidTicketException(
                    "Invalid number of tickets."
                );
            }

            for (int i = 0; i < n; i++) {

                int id = sc.nextInt();
                String issue = sc.next();
                String statusInput = sc.next();

                TicketStatus status;

                try {
                    status = TicketStatus.valueOf(
                        statusInput.toUpperCase()
                    );
                }
                catch (IllegalArgumentException e) {
                    throw new InvalidTicketException(
                        "Unsupported ticket status."
                    );
                }

                Ticket ticket = new Ticket(
                    id, "", issue, "", status
                );

                manager.addTicket(ticket);
            }

            int removedCount =
                cleanup.removeClosedTickets(manager);

            report.displayCleanupReport(
                manager, removedCount
            );

        }
        catch (InvalidTicketException e) {

            System.out.println(
                "InvalidTicketException: " + e.getMessage()
            );
        }

        sc.close();
    }
}

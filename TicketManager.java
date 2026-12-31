

import java.util.ArrayList;

public class TicketManager {
    ArrayList<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket) throws InvalidTicketException {

        if (ticket.ticketId <= 0) {
            throw new InvalidTicketException("Ticket ID must be positive.");
        }

        for (Ticket t : tickets) {
            if (t.ticketId == ticket.ticketId) {
                throw new InvalidTicketException("Duplicate ticket ID.");
            }
        }

        if (ticket.issue == null || ticket.issue.trim().isEmpty()) {
            throw new InvalidTicketException("Issue description cannot be empty.");
        }

        if (ticket.status == null) {
            throw new InvalidTicketException("Unsupported ticket status.");
        }

        tickets.add(ticket);
        System.out.println("Ticket added successfully!");
    }

    public void displayTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket t : tickets) {
            t.displayTicket();
        }
    }

    public void searchTicket(int id) {
        for (Ticket t : tickets) {
            if (t.ticketId == id) {
                t.displayTicket();
                return;
            }
        }
        System.out.println("Ticket not found!");
    }
}

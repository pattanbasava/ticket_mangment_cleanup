git 
import java.util.HashSet;
import java.util.Iterator;

public class TicketCleanup {

    // Original method: Remove duplicate tickets- Basavaprabhu
    public void removeDuplicates(TicketManager manager) {

        HashSet<String> uniqueTickets = new HashSet<>();
        Iterator<Ticket> iterator = manager.tickets.iterator();

        while (iterator.hasNext()) {

            Ticket t = iterator.next();

            String key = t.customerName.toLowerCase().trim()
                    + "|" + t.issue.toLowerCase().trim();

            if (!uniqueTickets.add(key)) {

                iterator.remove();

                System.out.println("Duplicate ticket removed: "
                        + t.ticketId);
            }
        }
    }

    // Original method: Remove invalid tickets - Basavaprabhu 
    public void removeInvalidTickets(TicketManager manager) {

        Iterator<Ticket> iterator = manager.tickets.iterator();

        while (iterator.hasNext()) {

            Ticket t = iterator.next();

            if (t.customerName == null ||
                t.customerName.trim().isEmpty() ||
                t.issue == null ||
                t.issue.trim().isEmpty() ||
                t.priority == null ||
                t.status == null) {

                System.out.println("Invalid ticket removed: "
                        + t.ticketId);

                iterator.remove();
            }
        }
    }

    // New method: Remove closed tickets - Manas 
    public int removeClosedTickets(TicketManager manager) {

        int removedCount = 0;

        Iterator<Ticket> iterator = manager.tickets.iterator();

        while (iterator.hasNext()) {

            Ticket t = iterator.next();

            if (t.status == TicketStatus.CLOSED) {

                iterator.remove();
                removedCount++;
            }
        }

        return removedCount;
    }
}


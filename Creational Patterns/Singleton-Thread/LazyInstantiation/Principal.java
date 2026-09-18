public class Principal {

    int noOfOngoingEvents;
    boolean eventApproved;
    static Principal p;

    private Principal() {
        this.noOfOngoingEvents = 0;
        this.eventApproved = false;
    }

    public static synchronized Principal createPrincipal() {
        if(p == null) {
            p = new Principal();
        }
        return p;
    }

    public boolean approveEvent() {
        if(noOfOngoingEvents < 1) {
            eventApproved = true;
            noOfOngoingEvents++;
            System.out.println("Event Approved");
        } else {
            eventApproved = false;
            System.out.println("Event Disapproved");
        }

        return eventApproved;
    }
    
}
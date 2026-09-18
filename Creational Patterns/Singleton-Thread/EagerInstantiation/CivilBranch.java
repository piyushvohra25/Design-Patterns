public class CivilBranch {

    boolean eventApproved;

    public void conductCivilEvent() {
        Principal p = Principal.createPrincipal();
        eventApproved = p.approveEvent();

        if(eventApproved) {
            System.out.println("Conduct Civil Event and enjoy");
        } else {
            System.out.println("Request Rejected");
        }
    }

}
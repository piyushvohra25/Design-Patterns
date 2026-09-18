public class CSEBranch {

    boolean eventApproved;

    public void conductPolaris() {
        Principal p = Principal.createPrincipal();
        eventApproved = p.approveEvent();

        if(eventApproved) {
            System.out.println("Conduct Polaris and enjoy");
        } else {
            System.out.println("Request Rejected");
        }
    }
    
}
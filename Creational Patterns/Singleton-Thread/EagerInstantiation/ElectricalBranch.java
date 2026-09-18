public class ElectricalBranch {

    boolean eventApproved;

    public void conductElectro() {
        Principal p = Principal.createPrincipal();
        eventApproved = p.approveEvent();

        if(eventApproved) {
            System.out.println("Conduct Electro and enjoy");
        } else {
            System.out.println("Request Rejected");
        }
    }
    
}
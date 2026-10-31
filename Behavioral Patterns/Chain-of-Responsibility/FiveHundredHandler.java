public class FiveHundredHandler implements Handler {

    public int totalNotes;
    public int pendingAmount;

    public FiveHundredHandler(int totalNotes, int pendingAmount) {
        this.totalNotes = totalNotes;
        this.pendingAmount = pendingAmount;
    }

    public void processRequest() {
        if(pendingAmount >= 500) {
            int fiveHundredNotes = pendingAmount / 500;
            System.out.println("500 Notes: "+fiveHundredNotes);
            totalNotes += fiveHundredNotes;
            pendingAmount %= 500;
        }

        callNextHandler(); 
    }

    public void callNextHandler() {
        if(pendingAmount >= 100) {
            Handler oneHundred = new OneHundredHandler(totalNotes, pendingAmount);
            oneHundred.processRequest();
        } else {
            System.out.println("Total Notes: "+totalNotes);
            System.out.println("Pending Amount: "+pendingAmount);
        }
    }
    
}
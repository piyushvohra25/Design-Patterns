public class TwoThousandHandler implements Handler {

    public int totalNotes;
    public int pendingAmount;

    public TwoThousandHandler(int totalNotes, int pendingAmount) {
        this.totalNotes = totalNotes;
        this.pendingAmount = pendingAmount;
    }

    public void processRequest() {
        if(pendingAmount >= 2000) {
            int twoThousandNotes = pendingAmount / 2000;
            System.out.println("2000 Notes: "+twoThousandNotes);
            totalNotes += twoThousandNotes;
            pendingAmount %= 2000;
        }

        callNextHandler(); 
    }

    public void callNextHandler() {
        if(pendingAmount >= 500) {
            Handler fiveHundred = new FiveHundredHandler(totalNotes, pendingAmount);
            fiveHundred.processRequest();
        } else if(pendingAmount >= 100) {
            Handler oneHundred = new OneHundredHandler(totalNotes, pendingAmount);
            oneHundred.processRequest();
        } else {
            System.out.println("Total Notes: "+totalNotes);
            System.out.println("Pending Amount: "+pendingAmount);
        }
    }
    
}
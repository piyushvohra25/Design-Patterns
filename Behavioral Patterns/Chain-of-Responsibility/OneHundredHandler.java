public class OneHundredHandler implements Handler {

    public int totalNotes;
    public int pendingAmount;

    public OneHundredHandler(int totalNotes, int pendingAmount) {
        this.totalNotes = totalNotes;
        this.pendingAmount = pendingAmount;
    }

    public void processRequest() {
        if(pendingAmount >= 100) {
            int oneHundredNotes = pendingAmount / 100;
            System.out.println("100 Notes: "+oneHundredNotes);
            totalNotes += oneHundredNotes;
            pendingAmount %= 100;
        }

        callNextHandler(); 
    }

    public void callNextHandler() {
        System.out.println("Total Notes: "+totalNotes);
        System.out.println("Pending Amount: "+pendingAmount);
    }
    
}
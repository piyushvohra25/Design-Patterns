public class Main {
    
    public static void main(String[] args) {

        CSEBranch cse = new CSEBranch();
        cse.conductPolaris();

        ElectricalBranch e = new ElectricalBranch();
        e.conductElectro();

        CivilBranch c = new CivilBranch();
        c.conductCivilEvent();
    }
    
}
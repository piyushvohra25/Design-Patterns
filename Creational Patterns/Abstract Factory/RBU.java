public class RBU {

    Chair c;
    Table t;
    Cupboard cp;
    FurnitureFactory f;

    public RBU(FurnitureFactory f) {
        this.f = f;
        this.c = f.createChair();
        this.t = f.createTable();
        this.cp = f.createCupboard();
    }

    public void setupClass() {
        c.sit();
        cp.put();
    }

    public void setupCanteen() {
        c.sit();
        t.eat();
    }
}
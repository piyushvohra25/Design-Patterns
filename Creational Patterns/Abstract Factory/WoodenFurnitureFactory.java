public class WoodenFurnitureFactory implements FurnitureFactory {

    public Chair createChair() {
        return new WoodenChair();
    }

    public Table createTable() {
        return new WoodenTable();
    }

    public Cupboard createCupboard() {
        return new WoodenCupboard();
    }

}
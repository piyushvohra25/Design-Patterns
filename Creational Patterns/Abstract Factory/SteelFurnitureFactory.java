public class SteelFurnitureFactory implements FurnitureFactory {

    public Chair createChair() {
        return new SteelChair();
    }

    public Table createTable() {
        return new SteelTable();
    }

    public Cupboard createCupboard() {
        return new SteelCupboard();
    }

}
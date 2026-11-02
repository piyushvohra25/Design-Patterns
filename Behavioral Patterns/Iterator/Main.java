public class Main {

    public static void main(String args[]) {
        BreakfastMenu bm = new BreakfastMenu();
        LunchMenu lm = new LunchMenu();

        bm.addItem("Sandwich", "Grilled cheese sandwich", true, 40);
        bm.addItem("Dosa", "Masala dosa with sabji", true, 60);
        bm.addItem("Burger", "Chicken Burger", false, 50);

        lm.addItem("Roti", "Tandoori Roti", true, 20.5);
        lm.addItem("Palak Paneer", "Smashed palak with paneer cubes", true, 250);
        lm.addItem("Soup of the day", "Karela Soup", true, 100);

        Waitress w = new Waitress(bm, lm);
        w.printMenu();
    }

}
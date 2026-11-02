public class Waitress {

    Menu breakfastMenu;
    Menu lunchMenu;

    public Waitress(Menu breakfastMenu, Menu lunchMenu) {
        this.breakfastMenu = breakfastMenu;
        this.lunchMenu = lunchMenu;
    }

    public void printMenu() {
        Iterator breakfastIterator = breakfastMenu.createIterator();
        Iterator lunchIterator = lunchMenu.createIterator();

        System.out.println("\nBREAKFAST MENU:");
        printMenu(breakfastIterator);

        System.out.println("\nLUNCH MENU:");
        printMenu(lunchIterator);
    }

    private void printMenu(Iterator i) {
        while(i.hasNext()) {
            MenuItem item = (MenuItem)i.next();
            System.out.print(item.getName() + ", ");
            System.out.print(item.getPrice() + " -- ");
            System.out.println(item.getDescription());
        }
    }

}
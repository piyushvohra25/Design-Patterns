public interface Subject {

    public void addCustomer(Observer o);

    public void removeCustomer(Observer o);

    public void notification(String message);

    public void updateStock(String updateMsg);

}
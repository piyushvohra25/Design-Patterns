public class File implements MyFolder {

    public String fileName;
    public int size;

    public File(String fileName, int size) {
        this.fileName = fileName;
        this.size = size;
    }

    @Override
    public int showSize() {
        return size;
    }

    @Override public void myData() {
        System.out.println("File Name: " + fileName);
    }
    
}
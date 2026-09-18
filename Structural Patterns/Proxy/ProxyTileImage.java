public class ProxyTileImage implements Image {

    String name;
    RealHDImage realImg;

    public ProxyTileImage(String name) {
        this.name = name;
        loadSmallCompressedImage(name);
    }

    public void loadSmallCompressedImage(String name) {
        System.out.println("Stopped expensive loading and started loading compressed tile of"+" "+name);
    }

    public String getFileName() {
        return name;
    }

    public void display() {
        if(realImg == null) {
            realImg = new RealHDImage(name);
            realImg.display();
        }
    }

}
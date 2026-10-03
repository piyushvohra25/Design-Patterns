import java.util.*;

public class Folder implements MyFolder {

    public String folderName;
    public int totalSize;
    public List<MyFolder> folderList = new ArrayList<>();

    public Folder(String folderName) {
        this.folderName = folderName;
    }

    public void add(MyFolder mf) {
        folderList.add(mf);
        totalSize += mf.showSize();
    }

    @Override
    public int showSize() {
        return totalSize;
    }

    @Override
    public void myData() {
        for(MyFolder mf : folderList) {
            mf.myData();
        }
    }
    
}